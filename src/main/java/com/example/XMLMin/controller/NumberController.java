package com.example.XMLMin.controller;

import com.example.XMLMin.Service.NumberService;
import com.example.XMLMin.dto.NumberDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/numbers")
@Tag(name = "Number Controller", description = "Контроллер для поиска N-ого минимального числа в Excel файле")
public class NumberController {

    private final NumberService numberService;

    public NumberController(NumberService numberService) {
        this.numberService = numberService;
    }

    @PostMapping("find")
    @Operation(summary = "Найти N-ное минимальное число",
            description = "Принимает путь к файлу XLSX и число N, возвращает N-ное минимальное число")
    @ApiResponse(responseCode = "200", description = "Успешный поиск",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = Integer.class))
    )
    @ApiResponse(responseCode = "400",
            description = "Ошибка при обработке файла: файл не найден")
    public ResponseEntity<?> findMinNumber(@RequestBody NumberDto request) {
        try {
            int result = numberService.findMinNumberQuickSelect(request.filePath(), request.n());
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Ошибка: " + e.getMessage());
        }
    }
}

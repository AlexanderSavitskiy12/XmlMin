package com.example.XMLMin.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record NumberDto(

    @Schema(description = "Путь к локальному файлу в формате xlsx", example = "D:/folder/numbers.xlsx")
    String filePath,

    @Schema(description = "Порядковый номер минимального числа (N)", example = "5")
    int n
){ }

package com.example.XMLMin.Service;

import com.example.XMLMin.Util.QuickSelect;
import com.example.XMLMin.XmlUtil.XmlHandler;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class NumberService {

    private final QuickSelect quickSelect;

    public NumberService(QuickSelect quickSelect) {
        this.quickSelect = quickSelect;
    }

    public int findMinNumberQuickSelect(String filePath, int n) throws IOException {
        if (n <= 0) {
            throw new IllegalArgumentException("N должно быть положительным числом");
        }

        // Сначала читаем все числа из файла
        List<Integer> numbers = XmlHandler.readNumbersFromFile(filePath);

        if (n > numbers.size()) {
            throw new IllegalArgumentException("В файле меньше чем " + n + " чисел");
        }

        return quickSelect.findNthMin(
                numbers.stream()
                        .mapToInt(Integer::intValue)
                        .toArray(),
                n);
    }

}

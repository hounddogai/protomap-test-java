package com.acme.finance.regreport.filing.window;

import java.util.ArrayList;
import java.util.List;

public record FilingForecastCodeLengthRule(int maxLength) implements FilingForecastRule {
    @Override
    public List<String> check(FilingForecast item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}

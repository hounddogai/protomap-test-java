package com.acme.finance.closeops.periodclose.forecast;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseForecastCodeLengthRule(int maxLength) implements PeriodCloseForecastRule {
    @Override
    public List<String> check(PeriodCloseForecast item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}

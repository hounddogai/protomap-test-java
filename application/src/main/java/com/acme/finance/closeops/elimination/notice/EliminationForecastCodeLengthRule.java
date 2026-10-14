package com.acme.finance.closeops.elimination.notice;

import java.util.ArrayList;
import java.util.List;

public record EliminationForecastCodeLengthRule(int maxLength) implements EliminationForecastRule {
    @Override
    public List<String> check(EliminationForecast item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}

package com.acme.finance.investor.capitalcall.estimate;

import java.util.ArrayList;
import java.util.List;

public record LegacyCapitalCallForecastCodeLengthRule(int maxLength) implements LegacyCapitalCallForecastRule {
    @Override
    public List<String> check(LegacyCapitalCallForecast item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}

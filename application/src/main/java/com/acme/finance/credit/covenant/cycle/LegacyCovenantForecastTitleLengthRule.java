package com.acme.finance.credit.covenant.cycle;

import java.util.ArrayList;
import java.util.List;

public record LegacyCovenantForecastTitleLengthRule(int maxLength) implements LegacyCovenantForecastRule {
    @Override
    public List<String> check(LegacyCovenantForecast item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}

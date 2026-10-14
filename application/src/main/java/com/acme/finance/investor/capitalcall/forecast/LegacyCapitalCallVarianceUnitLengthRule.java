package com.acme.finance.investor.capitalcall.forecast;

import java.util.ArrayList;
import java.util.List;

public record LegacyCapitalCallVarianceUnitLengthRule(int maxLength) implements LegacyCapitalCallVarianceRule {
    @Override
    public List<String> check(LegacyCapitalCallVariance item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}

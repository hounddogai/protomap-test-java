package com.acme.finance.investor.capitalcall.variance;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCapitalCallVarianceUnitLengthRule(int maxLength) implements AdaptiveCapitalCallVarianceRule {
    @Override
    public List<String> check(AdaptiveCapitalCallVariance item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}

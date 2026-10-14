package com.acme.finance.investor.capitalcall.estimate;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallVarianceLabelLengthRule(int maxLength) implements CapitalCallVarianceRule {
    @Override
    public List<String> check(CapitalCallVariance item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}

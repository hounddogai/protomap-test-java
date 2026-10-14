package com.acme.finance.taxops.filing.entry;

import java.util.ArrayList;
import java.util.List;

public record DefaultFilingVarianceCountryLengthRule(int maxLength) implements DefaultFilingVarianceRule {
    @Override
    public List<String> check(DefaultFilingVariance item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}

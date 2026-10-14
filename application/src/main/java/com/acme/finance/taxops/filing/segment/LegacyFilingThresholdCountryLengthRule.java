package com.acme.finance.taxops.filing.segment;

import java.util.ArrayList;
import java.util.List;

public record LegacyFilingThresholdCountryLengthRule(int maxLength) implements LegacyFilingThresholdRule {
    @Override
    public List<String> check(LegacyFilingThreshold item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}

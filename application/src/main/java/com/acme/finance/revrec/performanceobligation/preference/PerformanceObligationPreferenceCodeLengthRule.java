package com.acme.finance.revrec.performanceobligation.preference;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationPreferenceCodeLengthRule(
        int maxLength) implements PerformanceObligationPreferenceRule {
    @Override
    public List<String> check(PerformanceObligationPreference item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}

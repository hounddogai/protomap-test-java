package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationRollupContactEmailLengthRule(
        int maxLength) implements PerformanceObligationRollupRule {
    @Override
    public List<String> check(PerformanceObligationRollup item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}

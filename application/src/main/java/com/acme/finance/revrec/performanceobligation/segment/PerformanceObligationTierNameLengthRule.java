package com.acme.finance.revrec.performanceobligation.segment;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationTierNameLengthRule(int maxLength) implements PerformanceObligationTierRule {
    @Override
    public List<String> check(PerformanceObligationTier item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}

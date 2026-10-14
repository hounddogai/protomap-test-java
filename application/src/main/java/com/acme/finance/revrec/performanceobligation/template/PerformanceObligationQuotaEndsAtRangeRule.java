package com.acme.finance.revrec.performanceobligation.template;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationQuotaEndsAtRangeRule(int min, int max) implements PerformanceObligationQuotaRule {
    @Override
    public List<String> check(PerformanceObligationQuota item) {
        int value = item.getEndsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ends at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}

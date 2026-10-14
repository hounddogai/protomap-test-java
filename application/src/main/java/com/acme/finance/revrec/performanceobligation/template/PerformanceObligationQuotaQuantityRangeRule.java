package com.acme.finance.revrec.performanceobligation.template;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationQuotaQuantityRangeRule(int min, int max) implements PerformanceObligationQuotaRule {
    @Override
    public List<String> check(PerformanceObligationQuota item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}

package com.acme.finance.revrec.performanceobligation.adjustment;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationTargetRequiredCodeRule(String message) implements PerformanceObligationTargetRule {
    @Override
    public List<String> check(PerformanceObligationTarget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}

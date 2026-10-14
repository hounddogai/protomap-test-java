package com.acme.finance.revrec.performanceobligation.obligationsegment;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationAssignmentRequiredCodeRule(
        String message) implements PerformanceObligationAssignmentRule {
    @Override
    public List<String> check(PerformanceObligationAssignment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}

package com.acme.finance.revrec.performanceobligation.obligationsegment;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationAssignmentTaxRateRangeRule(
        double min,
        double max) implements PerformanceObligationAssignmentRule {
    @Override
    public List<String> check(PerformanceObligationAssignment item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}

package com.acme.finance.revrec.performanceobligation.segment;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationBundleInterestRateRangeRule(
        double min,
        double max) implements PerformanceObligationBundleRule {
    @Override
    public List<String> check(PerformanceObligationBundle item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}

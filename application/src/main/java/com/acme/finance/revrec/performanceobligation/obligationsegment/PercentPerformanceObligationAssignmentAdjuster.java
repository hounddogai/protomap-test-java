package com.acme.finance.revrec.performanceobligation.obligationsegment;

public record PercentPerformanceObligationAssignmentAdjuster(
        double percent) implements PerformanceObligationAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PerformanceObligationAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

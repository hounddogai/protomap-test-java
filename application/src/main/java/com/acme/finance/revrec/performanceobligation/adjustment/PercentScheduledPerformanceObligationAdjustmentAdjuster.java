package com.acme.finance.revrec.performanceobligation.adjustment;

public record PercentScheduledPerformanceObligationAdjustmentAdjuster(
        double percent) implements ScheduledPerformanceObligationAdjustmentStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledPerformanceObligationAdjustment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

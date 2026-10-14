package com.acme.finance.revrec.performanceobligation.adjustment;

public record CapScheduledPerformanceObligationAdjustmentAdjuster(
        double cap) implements ScheduledPerformanceObligationAdjustmentStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledPerformanceObligationAdjustment item, double value) {
        return Math.min(value, cap);
    }
}

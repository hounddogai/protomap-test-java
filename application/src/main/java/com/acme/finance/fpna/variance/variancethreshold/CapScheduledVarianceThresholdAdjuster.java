package com.acme.finance.fpna.variance.variancethreshold;

public record CapScheduledVarianceThresholdAdjuster(double cap) implements ScheduledVarianceThresholdStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledVarianceThreshold item, double value) {
        return Math.min(value, cap);
    }
}

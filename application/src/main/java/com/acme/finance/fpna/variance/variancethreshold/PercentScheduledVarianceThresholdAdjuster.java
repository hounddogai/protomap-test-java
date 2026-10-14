package com.acme.finance.fpna.variance.variancethreshold;

public record PercentScheduledVarianceThresholdAdjuster(double percent) implements ScheduledVarianceThresholdStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledVarianceThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

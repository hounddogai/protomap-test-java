package com.acme.finance.fpna.planversion.preference;

public record PercentStrictPlanVersionThresholdAdjuster(double percent) implements StrictPlanVersionThresholdFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictPlanVersionThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

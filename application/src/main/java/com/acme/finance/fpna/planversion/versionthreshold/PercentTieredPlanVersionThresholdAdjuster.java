package com.acme.finance.fpna.planversion.versionthreshold;

public record PercentTieredPlanVersionThresholdAdjuster(double percent) implements TieredPlanVersionThresholdFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredPlanVersionThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

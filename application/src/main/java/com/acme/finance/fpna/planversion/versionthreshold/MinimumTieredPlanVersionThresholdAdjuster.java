package com.acme.finance.fpna.planversion.versionthreshold;

public record MinimumTieredPlanVersionThresholdAdjuster(double minimum) implements TieredPlanVersionThresholdFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredPlanVersionThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

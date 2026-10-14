package com.acme.finance.fpna.planversion.policy;

public record PercentTieredPlanVersionOverrideAdjuster(double percent) implements TieredPlanVersionOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredPlanVersionOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

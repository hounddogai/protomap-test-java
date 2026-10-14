package com.acme.finance.fpna.planversion.tier;

public record PercentTieredPlanVersionRuleAdjuster(double percent) implements TieredPlanVersionRuleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredPlanVersionRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

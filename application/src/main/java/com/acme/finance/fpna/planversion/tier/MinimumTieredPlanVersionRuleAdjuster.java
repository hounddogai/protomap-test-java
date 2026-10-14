package com.acme.finance.fpna.planversion.tier;

public record MinimumTieredPlanVersionRuleAdjuster(double minimum) implements TieredPlanVersionRuleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredPlanVersionRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

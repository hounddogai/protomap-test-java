package com.acme.finance.fpna.planversion.rollup;

public record MinimumPlanVersionRollupAdjuster(double minimum) implements PlanVersionRollupFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PlanVersionRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

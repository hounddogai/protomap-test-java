package com.acme.finance.fpna.planversion.bundle;

public record MinimumStrictPlanVersionRollupAdjuster(double minimum) implements StrictPlanVersionRollupAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictPlanVersionRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

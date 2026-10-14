package com.acme.finance.fpna.planversion.slot;

public record MinimumScheduledPlanVersionRollupAdjuster(double minimum) implements ScheduledPlanVersionRollupAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledPlanVersionRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

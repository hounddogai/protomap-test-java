package com.acme.finance.fpna.planversion.baseline;

public record MinimumScheduledPlanVersionRequestAdjuster(double minimum) implements ScheduledPlanVersionRequestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledPlanVersionRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

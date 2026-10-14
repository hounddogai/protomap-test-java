package com.acme.finance.fpna.planversion.bundle;

public record MinimumPlanVersionVarianceAdjuster(double minimum) implements PlanVersionVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PlanVersionVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

package com.acme.finance.fpna.planversion.variance;

public record MinimumPlanVersionOverrideAdjuster(double minimum) implements PlanVersionOverrideModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PlanVersionOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

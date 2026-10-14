package com.acme.finance.fpna.planversion.item;

public record MinimumPlanVersionItemAdjuster(double minimum) implements PlanVersionItemStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PlanVersionItem item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

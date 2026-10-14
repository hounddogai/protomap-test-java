package com.acme.finance.fpna.allocation.plan;

public record MinimumAllocationPlanAdjuster(double minimum) implements AllocationPlanModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationPlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

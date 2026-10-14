package com.acme.finance.fpna.allocation.plan;

public record MinimumAllocationProfileAdjuster(double minimum) implements AllocationProfileModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

package com.acme.finance.investor.allocation.entry;

public record MinimumAllocationBaselineAdjuster(double minimum) implements AllocationBaselineModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

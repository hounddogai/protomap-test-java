package com.acme.finance.taxops.filing.allocation;

public record MinimumCappedFilingAllocationAdjuster(double minimum) implements CappedFilingAllocationModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedFilingAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

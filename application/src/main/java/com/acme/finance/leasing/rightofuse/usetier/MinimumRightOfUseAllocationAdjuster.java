package com.acme.finance.leasing.rightofuse.usetier;

public record MinimumRightOfUseAllocationAdjuster(double minimum) implements RightOfUseAllocationFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RightOfUseAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

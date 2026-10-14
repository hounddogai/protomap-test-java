package com.acme.finance.leasing.rightofuse.checkpoint;

public record MinimumPendingRightOfUseAllocationAdjuster(
        double minimum) implements PendingRightOfUseAllocationModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingRightOfUseAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

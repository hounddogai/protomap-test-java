package com.acme.finance.leasing.rightofuse.checkpoint;

public record CapPendingRightOfUseAllocationAdjuster(double cap) implements PendingRightOfUseAllocationModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingRightOfUseAllocation item, double value) {
        return Math.min(value, cap);
    }
}

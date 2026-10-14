package com.acme.finance.leasing.rightofuse.usetier;

public record CapRightOfUseAllocationAdjuster(double cap) implements RightOfUseAllocationFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RightOfUseAllocation item, double value) {
        return Math.min(value, cap);
    }
}

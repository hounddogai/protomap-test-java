package com.acme.finance.leasing.rightofuse.preference;

public record CapScheduledRightOfUseAllocationAdjuster(double cap) implements ScheduledRightOfUseAllocationStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledRightOfUseAllocation item, double value) {
        return Math.min(value, cap);
    }
}

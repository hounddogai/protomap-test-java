package com.acme.finance.closeops.periodclose.digest;

public record CapScheduledPeriodCloseAllocationAdjuster(double cap) implements ScheduledPeriodCloseAllocationFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledPeriodCloseAllocation item, double value) {
        return Math.min(value, cap);
    }
}

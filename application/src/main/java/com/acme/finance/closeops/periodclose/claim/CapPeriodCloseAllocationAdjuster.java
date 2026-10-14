package com.acme.finance.closeops.periodclose.claim;

public record CapPeriodCloseAllocationAdjuster(double cap) implements PeriodCloseAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PeriodCloseAllocation item, double value) {
        return Math.min(value, cap);
    }
}

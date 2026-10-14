package com.acme.finance.investor.allocation.pendingallocationadjustment;

public record CapAllocationRecordAdjuster(double cap) implements AllocationRecordStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AllocationRecord item, double value) {
        return Math.min(value, cap);
    }
}

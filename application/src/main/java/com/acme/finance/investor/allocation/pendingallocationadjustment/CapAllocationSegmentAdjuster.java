package com.acme.finance.investor.allocation.pendingallocationadjustment;

public record CapAllocationSegmentAdjuster(double cap) implements AllocationSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AllocationSegment item, double value) {
        return Math.min(value, cap);
    }
}

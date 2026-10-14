package com.acme.finance.investor.allocation.pendingallocationadjustment;

public record AllocationSegmentWeightOffsetAdjuster(double weight) implements AllocationSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("plus weight times %s", weight);
    }

    @Override
    public double adjust(AllocationSegment item, double value) {
        return value + item.getWeight() * weight;
    }
}

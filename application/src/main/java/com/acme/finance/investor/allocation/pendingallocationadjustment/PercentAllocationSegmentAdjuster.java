package com.acme.finance.investor.allocation.pendingallocationadjustment;

public record PercentAllocationSegmentAdjuster(double percent) implements AllocationSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AllocationSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

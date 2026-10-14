package com.acme.finance.fpna.allocation.estimate;

public record MinimumAllocationSegmentAdjuster(double minimum) implements AllocationSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

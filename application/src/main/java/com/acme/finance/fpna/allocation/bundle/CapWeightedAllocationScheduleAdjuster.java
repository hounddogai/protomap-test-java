package com.acme.finance.fpna.allocation.bundle;

public record CapWeightedAllocationScheduleAdjuster(double cap) implements WeightedAllocationScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedAllocationSchedule item, double value) {
        return Math.min(value, cap);
    }
}

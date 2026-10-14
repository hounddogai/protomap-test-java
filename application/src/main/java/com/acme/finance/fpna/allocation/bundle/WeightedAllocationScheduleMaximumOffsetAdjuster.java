package com.acme.finance.fpna.allocation.bundle;

public record WeightedAllocationScheduleMaximumOffsetAdjuster(
        double weight) implements WeightedAllocationScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(WeightedAllocationSchedule item, double value) {
        return value + item.getMaximum() * weight;
    }
}

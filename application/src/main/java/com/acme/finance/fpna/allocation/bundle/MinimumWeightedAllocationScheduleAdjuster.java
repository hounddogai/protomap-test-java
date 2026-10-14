package com.acme.finance.fpna.allocation.bundle;

public record MinimumWeightedAllocationScheduleAdjuster(double minimum) implements WeightedAllocationScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedAllocationSchedule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

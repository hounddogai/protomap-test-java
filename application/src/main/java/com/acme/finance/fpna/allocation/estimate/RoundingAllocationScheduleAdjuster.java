package com.acme.finance.fpna.allocation.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationScheduleAdjuster(double step) implements AllocationScheduleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationSchedule item, double value) {
        return Numbers.roundTo(value, step);
    }
}

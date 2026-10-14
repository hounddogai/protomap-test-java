package com.acme.finance.investor.allocation.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledAllocationCycleAdjuster(double step) implements ScheduledAllocationCycleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledAllocationCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}

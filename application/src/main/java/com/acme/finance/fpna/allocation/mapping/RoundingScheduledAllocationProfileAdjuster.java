package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledAllocationProfileAdjuster(double step) implements ScheduledAllocationProfileAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledAllocationProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}

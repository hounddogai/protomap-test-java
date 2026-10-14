package com.acme.finance.fpna.allocation.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledAllocationExceptionAdjuster(
        double step) implements ScheduledAllocationExceptionModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledAllocationException item, double value) {
        return Numbers.roundTo(value, step);
    }
}

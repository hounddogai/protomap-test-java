package com.acme.finance.cashmgmt.pool.entry;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackPoolEntryAdjuster(double step) implements FallbackPoolEntryStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackPoolEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}

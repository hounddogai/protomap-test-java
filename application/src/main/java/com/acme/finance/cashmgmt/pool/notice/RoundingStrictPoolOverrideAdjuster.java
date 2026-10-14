package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictPoolOverrideAdjuster(double step) implements StrictPoolOverrideModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictPoolOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}

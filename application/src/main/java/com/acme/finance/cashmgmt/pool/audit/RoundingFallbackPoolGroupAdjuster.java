package com.acme.finance.cashmgmt.pool.audit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackPoolGroupAdjuster(double step) implements FallbackPoolGroupModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackPoolGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}

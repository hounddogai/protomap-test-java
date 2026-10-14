package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPoolOverrideAdjuster(double step) implements PoolOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PoolOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}

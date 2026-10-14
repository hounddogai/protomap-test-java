package com.acme.finance.cashmgmt.pool.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPoolRollupAdjuster(double step) implements PoolRollupAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PoolRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}

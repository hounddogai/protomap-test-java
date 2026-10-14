package com.acme.finance.cashmgmt.pool.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPoolExceptionAdjuster(double step) implements PoolExceptionFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PoolException item, double value) {
        return Numbers.roundTo(value, step);
    }
}

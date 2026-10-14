package com.acme.finance.cashmgmt.pool.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPoolTargetAdjuster(double step) implements PoolTargetAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PoolTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}

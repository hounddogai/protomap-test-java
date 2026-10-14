package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPoolSnapshotAdjuster(double step) implements PoolSnapshotModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PoolSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}

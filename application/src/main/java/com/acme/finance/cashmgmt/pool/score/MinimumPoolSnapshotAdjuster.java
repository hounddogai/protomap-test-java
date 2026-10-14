package com.acme.finance.cashmgmt.pool.score;

public record MinimumPoolSnapshotAdjuster(double minimum) implements PoolSnapshotModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PoolSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

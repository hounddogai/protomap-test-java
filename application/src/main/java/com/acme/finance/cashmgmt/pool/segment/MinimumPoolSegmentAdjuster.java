package com.acme.finance.cashmgmt.pool.segment;

public record MinimumPoolSegmentAdjuster(double minimum) implements PoolSegmentStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PoolSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

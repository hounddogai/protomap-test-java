package com.acme.finance.cashmgmt.pool.segment;

public record CapPoolSegmentAdjuster(double cap) implements PoolSegmentStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PoolSegment item, double value) {
        return Math.min(value, cap);
    }
}

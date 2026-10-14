package com.acme.finance.cashmgmt.pool.milestone;

public record CapPoolScoreAdjuster(double cap) implements PoolScoreStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PoolScore item, double value) {
        return Math.min(value, cap);
    }
}

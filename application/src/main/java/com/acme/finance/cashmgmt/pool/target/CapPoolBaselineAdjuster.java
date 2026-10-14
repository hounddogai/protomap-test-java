package com.acme.finance.cashmgmt.pool.target;

public record CapPoolBaselineAdjuster(double cap) implements PoolBaselineModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PoolBaseline item, double value) {
        return Math.min(value, cap);
    }
}

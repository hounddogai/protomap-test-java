package com.acme.finance.cashmgmt.pool.mapping;

public record CapPoolMappingAdjuster(double cap) implements PoolMappingModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PoolMapping item, double value) {
        return Math.min(value, cap);
    }
}

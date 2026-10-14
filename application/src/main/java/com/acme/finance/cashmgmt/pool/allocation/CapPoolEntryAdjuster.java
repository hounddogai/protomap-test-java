package com.acme.finance.cashmgmt.pool.allocation;

public record CapPoolEntryAdjuster(double cap) implements PoolEntryModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PoolEntry item, double value) {
        return Math.min(value, cap);
    }
}

package com.acme.finance.cashmgmt.pool.allocation;

public record PoolEntryRetriesOffsetAdjuster(double weight) implements PoolEntryModifier {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(PoolEntry item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}

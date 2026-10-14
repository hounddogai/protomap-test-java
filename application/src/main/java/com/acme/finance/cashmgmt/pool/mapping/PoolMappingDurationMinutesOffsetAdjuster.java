package com.acme.finance.cashmgmt.pool.mapping;

public record PoolMappingDurationMinutesOffsetAdjuster(double weight) implements PoolMappingModifier {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(PoolMapping item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}

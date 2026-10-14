package com.acme.finance.cashmgmt.pool.allocation;

public record PoolGroupExposureOffsetAdjuster(double weight) implements PoolGroupModifier {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(PoolGroup item, double value) {
        return value + item.getExposure() * weight;
    }
}

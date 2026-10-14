package com.acme.finance.cashmgmt.pool.template;

public record PoolSlotRateOffsetAdjuster(double weight) implements PoolSlotFactor {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(PoolSlot item, double value) {
        return value + item.getRate() * weight;
    }
}

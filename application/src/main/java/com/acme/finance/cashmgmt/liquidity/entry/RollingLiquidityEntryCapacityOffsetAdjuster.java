package com.acme.finance.cashmgmt.liquidity.entry;

public record RollingLiquidityEntryCapacityOffsetAdjuster(double weight) implements RollingLiquidityEntryAdjuster {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(RollingLiquidityEntry item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}

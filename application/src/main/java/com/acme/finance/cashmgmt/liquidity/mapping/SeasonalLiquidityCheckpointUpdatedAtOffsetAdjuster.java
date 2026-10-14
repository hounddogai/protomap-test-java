package com.acme.finance.cashmgmt.liquidity.mapping;

public record SeasonalLiquidityCheckpointUpdatedAtOffsetAdjuster(
        double weight) implements SeasonalLiquidityCheckpointStep {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(SeasonalLiquidityCheckpoint item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}

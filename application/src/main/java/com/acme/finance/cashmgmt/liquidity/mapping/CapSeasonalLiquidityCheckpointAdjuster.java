package com.acme.finance.cashmgmt.liquidity.mapping;

public record CapSeasonalLiquidityCheckpointAdjuster(double cap) implements SeasonalLiquidityCheckpointStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalLiquidityCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}

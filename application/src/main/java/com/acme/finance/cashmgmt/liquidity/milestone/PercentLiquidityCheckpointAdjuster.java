package com.acme.finance.cashmgmt.liquidity.milestone;

public record PercentLiquidityCheckpointAdjuster(double percent) implements LiquidityCheckpointFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LiquidityCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

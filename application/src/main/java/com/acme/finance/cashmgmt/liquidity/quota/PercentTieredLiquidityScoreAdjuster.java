package com.acme.finance.cashmgmt.liquidity.quota;

public record PercentTieredLiquidityScoreAdjuster(double percent) implements TieredLiquidityScoreStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredLiquidityScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

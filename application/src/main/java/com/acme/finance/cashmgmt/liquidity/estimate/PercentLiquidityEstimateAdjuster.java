package com.acme.finance.cashmgmt.liquidity.estimate;

public record PercentLiquidityEstimateAdjuster(double percent) implements LiquidityEstimateFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LiquidityEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

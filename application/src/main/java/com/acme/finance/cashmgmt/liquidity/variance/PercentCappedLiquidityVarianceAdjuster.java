package com.acme.finance.cashmgmt.liquidity.variance;

public record PercentCappedLiquidityVarianceAdjuster(double percent) implements CappedLiquidityVarianceStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedLiquidityVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

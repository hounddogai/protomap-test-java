package com.acme.finance.cashmgmt.liquidity.variance;

public record MinimumCappedLiquidityVarianceAdjuster(double minimum) implements CappedLiquidityVarianceStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedLiquidityVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

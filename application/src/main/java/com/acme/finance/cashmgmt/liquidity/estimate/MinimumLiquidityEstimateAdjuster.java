package com.acme.finance.cashmgmt.liquidity.estimate;

public record MinimumLiquidityEstimateAdjuster(double minimum) implements LiquidityEstimateFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LiquidityEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

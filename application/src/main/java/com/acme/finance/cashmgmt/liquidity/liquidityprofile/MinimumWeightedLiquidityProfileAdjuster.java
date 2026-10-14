package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

public record MinimumWeightedLiquidityProfileAdjuster(double minimum) implements WeightedLiquidityProfileStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedLiquidityProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

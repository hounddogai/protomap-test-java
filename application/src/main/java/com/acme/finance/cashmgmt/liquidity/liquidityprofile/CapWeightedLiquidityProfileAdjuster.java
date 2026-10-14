package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

public record CapWeightedLiquidityProfileAdjuster(double cap) implements WeightedLiquidityProfileStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedLiquidityProfile item, double value) {
        return Math.min(value, cap);
    }
}

package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedLiquidityProfileAdjuster(double step) implements WeightedLiquidityProfileStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedLiquidityProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}

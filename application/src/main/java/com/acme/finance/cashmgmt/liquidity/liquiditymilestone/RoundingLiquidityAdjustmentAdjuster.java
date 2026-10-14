package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLiquidityAdjustmentAdjuster(double step) implements LiquidityAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LiquidityAdjustment item, double value) {
        return Numbers.roundTo(value, step);
    }
}

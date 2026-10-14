package com.acme.finance.cashmgmt.liquidity.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLiquidityThresholdAdjuster(double step) implements LiquidityThresholdModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LiquidityThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}

package com.acme.finance.cashmgmt.liquidity.milestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLiquidityCycleAdjuster(double step) implements LiquidityCycleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LiquidityCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}

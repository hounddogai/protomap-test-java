package com.acme.finance.cashmgmt.liquidity.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLiquidityOverrideAdjuster(double step) implements LiquidityOverrideStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LiquidityOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}

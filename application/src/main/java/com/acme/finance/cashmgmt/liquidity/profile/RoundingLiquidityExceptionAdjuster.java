package com.acme.finance.cashmgmt.liquidity.profile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLiquidityExceptionAdjuster(double step) implements LiquidityExceptionFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LiquidityException item, double value) {
        return Numbers.roundTo(value, step);
    }
}

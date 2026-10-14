package com.acme.finance.cashmgmt.liquidity.group;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLiquidityGroupAdjuster(double step) implements LiquidityGroupModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LiquidityGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}

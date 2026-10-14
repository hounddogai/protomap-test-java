package com.acme.finance.cashmgmt.liquidity.digest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLiquiditySegmentAdjuster(double step) implements LiquiditySegmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LiquiditySegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}

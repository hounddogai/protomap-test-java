package com.acme.finance.cashmgmt.liquidity.digest;

public record CapLiquiditySegmentAdjuster(double cap) implements LiquiditySegmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LiquiditySegment item, double value) {
        return Math.min(value, cap);
    }
}

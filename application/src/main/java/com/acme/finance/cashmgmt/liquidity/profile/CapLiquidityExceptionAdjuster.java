package com.acme.finance.cashmgmt.liquidity.profile;

public record CapLiquidityExceptionAdjuster(double cap) implements LiquidityExceptionFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LiquidityException item, double value) {
        return Math.min(value, cap);
    }
}

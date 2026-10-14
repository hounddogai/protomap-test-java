package com.acme.finance.cashmgmt.liquidity.overrideitem;

public record CapLiquidityOverrideAdjuster(double cap) implements LiquidityOverrideStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LiquidityOverride item, double value) {
        return Math.min(value, cap);
    }
}

package com.acme.finance.cashmgmt.liquidity.target;

public record CapLiquidityThresholdAdjuster(double cap) implements LiquidityThresholdModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LiquidityThreshold item, double value) {
        return Math.min(value, cap);
    }
}

package com.acme.finance.cashmgmt.liquidity.milestone;

public record CapLiquidityCycleAdjuster(double cap) implements LiquidityCycleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LiquidityCycle item, double value) {
        return Math.min(value, cap);
    }
}

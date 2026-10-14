package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

public record CapLiquidityAdjustmentAdjuster(double cap) implements LiquidityAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LiquidityAdjustment item, double value) {
        return Math.min(value, cap);
    }
}

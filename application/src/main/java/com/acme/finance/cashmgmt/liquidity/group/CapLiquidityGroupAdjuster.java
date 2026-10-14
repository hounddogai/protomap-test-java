package com.acme.finance.cashmgmt.liquidity.group;

public record CapLiquidityGroupAdjuster(double cap) implements LiquidityGroupModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LiquidityGroup item, double value) {
        return Math.min(value, cap);
    }
}

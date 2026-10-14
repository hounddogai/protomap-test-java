package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

public record CapLiquidityTemplateAdjuster(double cap) implements LiquidityTemplateFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LiquidityTemplate item, double value) {
        return Math.min(value, cap);
    }
}

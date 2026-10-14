package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

public record MinimumLiquidityTemplateAdjuster(double minimum) implements LiquidityTemplateFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LiquidityTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

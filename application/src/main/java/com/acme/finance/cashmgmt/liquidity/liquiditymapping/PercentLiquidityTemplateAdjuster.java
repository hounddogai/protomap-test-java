package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

public record PercentLiquidityTemplateAdjuster(double percent) implements LiquidityTemplateFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LiquidityTemplate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

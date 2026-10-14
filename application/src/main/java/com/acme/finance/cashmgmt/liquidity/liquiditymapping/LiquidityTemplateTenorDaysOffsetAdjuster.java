package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

public record LiquidityTemplateTenorDaysOffsetAdjuster(double weight) implements LiquidityTemplateFactor {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(LiquidityTemplate item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}

package com.acme.finance.cashmgmt.liquidity.request;

public record LiquidityRequestQuantityOffsetAdjuster(double weight) implements LiquidityRequestStep {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(LiquidityRequest item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}

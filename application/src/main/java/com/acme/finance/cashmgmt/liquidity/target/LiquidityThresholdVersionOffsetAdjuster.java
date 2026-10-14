package com.acme.finance.cashmgmt.liquidity.target;

public record LiquidityThresholdVersionOffsetAdjuster(double weight) implements LiquidityThresholdModifier {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(LiquidityThreshold item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}

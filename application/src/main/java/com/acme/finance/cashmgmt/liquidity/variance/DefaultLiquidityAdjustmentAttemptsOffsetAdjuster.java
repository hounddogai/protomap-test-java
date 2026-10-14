package com.acme.finance.cashmgmt.liquidity.variance;

public record DefaultLiquidityAdjustmentAttemptsOffsetAdjuster(
        double weight) implements DefaultLiquidityAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(DefaultLiquidityAdjustment item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}

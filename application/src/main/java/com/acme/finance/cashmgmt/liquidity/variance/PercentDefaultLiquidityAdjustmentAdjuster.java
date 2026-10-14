package com.acme.finance.cashmgmt.liquidity.variance;

public record PercentDefaultLiquidityAdjustmentAdjuster(double percent) implements DefaultLiquidityAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultLiquidityAdjustment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

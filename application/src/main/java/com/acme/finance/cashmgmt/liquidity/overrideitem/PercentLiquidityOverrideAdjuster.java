package com.acme.finance.cashmgmt.liquidity.overrideitem;

public record PercentLiquidityOverrideAdjuster(double percent) implements LiquidityOverrideStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LiquidityOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

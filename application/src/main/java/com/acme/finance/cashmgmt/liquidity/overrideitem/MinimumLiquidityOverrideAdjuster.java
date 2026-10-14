package com.acme.finance.cashmgmt.liquidity.overrideitem;

public record MinimumLiquidityOverrideAdjuster(double minimum) implements LiquidityOverrideStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LiquidityOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

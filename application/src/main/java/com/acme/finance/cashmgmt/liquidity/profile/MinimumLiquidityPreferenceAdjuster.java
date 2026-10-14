package com.acme.finance.cashmgmt.liquidity.profile;

public record MinimumLiquidityPreferenceAdjuster(double minimum) implements LiquidityPreferenceModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LiquidityPreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

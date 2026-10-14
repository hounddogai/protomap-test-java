package com.acme.finance.cashmgmt.liquidity.profile;

public record PercentLiquidityPreferenceAdjuster(double percent) implements LiquidityPreferenceModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LiquidityPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

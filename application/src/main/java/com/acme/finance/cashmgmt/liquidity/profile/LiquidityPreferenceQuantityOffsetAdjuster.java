package com.acme.finance.cashmgmt.liquidity.profile;

public record LiquidityPreferenceQuantityOffsetAdjuster(double weight) implements LiquidityPreferenceModifier {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(LiquidityPreference item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}

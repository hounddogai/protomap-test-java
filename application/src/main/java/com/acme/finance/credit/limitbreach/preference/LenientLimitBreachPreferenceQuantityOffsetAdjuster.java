package com.acme.finance.credit.limitbreach.preference;

public record LenientLimitBreachPreferenceQuantityOffsetAdjuster(
        double weight) implements LenientLimitBreachPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(LenientLimitBreachPreference item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}

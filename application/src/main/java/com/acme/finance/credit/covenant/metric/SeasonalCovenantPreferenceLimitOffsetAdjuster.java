package com.acme.finance.credit.covenant.metric;

public record SeasonalCovenantPreferenceLimitOffsetAdjuster(double weight) implements SeasonalCovenantPreferenceStep {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(SeasonalCovenantPreference item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}

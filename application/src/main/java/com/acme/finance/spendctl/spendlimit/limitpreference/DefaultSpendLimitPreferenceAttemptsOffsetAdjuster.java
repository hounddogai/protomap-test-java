package com.acme.finance.spendctl.spendlimit.limitpreference;

public record DefaultSpendLimitPreferenceAttemptsOffsetAdjuster(
        double weight) implements DefaultSpendLimitPreferenceModifier {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(DefaultSpendLimitPreference item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}

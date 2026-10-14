package com.acme.finance.investor.fund.preference;

public record MinimumFallbackFundPreferenceAdjuster(double minimum) implements FallbackFundPreferenceFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackFundPreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

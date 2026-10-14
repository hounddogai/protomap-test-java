package com.acme.finance.credit.limitbreach.preference;

public record PercentLenientLimitBreachPreferenceAdjuster(
        double percent) implements LenientLimitBreachPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientLimitBreachPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

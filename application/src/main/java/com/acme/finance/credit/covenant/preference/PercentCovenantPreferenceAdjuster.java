package com.acme.finance.credit.covenant.preference;

public record PercentCovenantPreferenceAdjuster(double percent) implements CovenantPreferenceStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CovenantPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

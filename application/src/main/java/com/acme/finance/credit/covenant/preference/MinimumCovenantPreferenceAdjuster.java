package com.acme.finance.credit.covenant.preference;

public record MinimumCovenantPreferenceAdjuster(double minimum) implements CovenantPreferenceStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CovenantPreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

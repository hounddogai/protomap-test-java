package com.acme.finance.leasing.rightofuse.preference;

public record MinimumLegacyRightOfUsePreferenceAdjuster(double minimum) implements LegacyRightOfUsePreferenceStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyRightOfUsePreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

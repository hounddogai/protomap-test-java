package com.acme.finance.leasing.lease.preference;

public record MinimumLeasePreferenceAdjuster(double minimum) implements LeasePreferenceModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LeasePreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

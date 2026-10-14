package com.acme.finance.leasing.lease.leasepreference;

public record MinimumRollingLeasePreferenceAdjuster(double minimum) implements RollingLeasePreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingLeasePreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

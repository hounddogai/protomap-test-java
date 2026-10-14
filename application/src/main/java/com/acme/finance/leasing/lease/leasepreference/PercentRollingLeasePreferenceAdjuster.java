package com.acme.finance.leasing.lease.leasepreference;

public record PercentRollingLeasePreferenceAdjuster(double percent) implements RollingLeasePreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingLeasePreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

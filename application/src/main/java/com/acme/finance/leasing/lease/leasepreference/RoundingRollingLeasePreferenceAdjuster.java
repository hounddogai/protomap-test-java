package com.acme.finance.leasing.lease.leasepreference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingLeasePreferenceAdjuster(double step) implements RollingLeasePreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingLeasePreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}

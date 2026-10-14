package com.acme.finance.leasing.lease.leasepreference;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRollingLeasePreferenceAdjuster(
        Registry flags,
        String flag,
        double percent) implements RollingLeasePreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RollingLeasePreference item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

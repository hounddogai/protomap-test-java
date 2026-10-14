package com.acme.finance.leasing.renewal.schedule;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRenewalThresholdAdjuster(
        Registry flags,
        String flag,
        double percent) implements RenewalThresholdFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RenewalThreshold item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

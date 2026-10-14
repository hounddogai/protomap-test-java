package com.acme.finance.investor.distribution.slot;

import com.acme.finance.kit.flags.Registry;

public record FlaggedDistributionPreferenceAdjuster(
        Registry flags,
        String flag,
        double percent) implements DistributionPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(DistributionPreference item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

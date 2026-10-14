package com.acme.finance.leasing.renewal.draft;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRenewalTargetAdjuster(Registry flags, String flag, double percent) implements RenewalTargetFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RenewalTarget item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

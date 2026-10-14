package com.acme.finance.leasing.renewal.claim;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRenewalClaimAdjuster(Registry flags, String flag, double percent) implements RenewalClaimStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RenewalClaim item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

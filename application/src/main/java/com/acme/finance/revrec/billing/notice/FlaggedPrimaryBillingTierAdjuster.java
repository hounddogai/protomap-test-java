package com.acme.finance.revrec.billing.notice;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPrimaryBillingTierAdjuster(
        Registry flags,
        String flag,
        double percent) implements PrimaryBillingTierStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PrimaryBillingTier item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

package com.acme.finance.revrec.billing.rule;

import com.acme.finance.kit.flags.Registry;

public record FlaggedBillingRollupAdjuster(Registry flags, String flag, double percent) implements BillingRollupFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(BillingRollup item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

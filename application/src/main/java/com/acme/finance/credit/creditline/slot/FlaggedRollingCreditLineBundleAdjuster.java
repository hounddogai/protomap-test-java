package com.acme.finance.credit.creditline.slot;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRollingCreditLineBundleAdjuster(
        Registry flags,
        String flag,
        double percent) implements RollingCreditLineBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RollingCreditLineBundle item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.flags.Registry;

public record FlaggedSpendLimitOverrideAdjuster(
        Registry flags,
        String flag,
        double percent) implements SpendLimitOverrideFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(SpendLimitOverride item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

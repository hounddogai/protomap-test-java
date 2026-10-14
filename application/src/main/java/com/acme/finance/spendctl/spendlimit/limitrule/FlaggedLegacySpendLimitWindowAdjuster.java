package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLegacySpendLimitWindowAdjuster(
        Registry flags,
        String flag,
        double percent) implements LegacySpendLimitWindowFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LegacySpendLimitWindow item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

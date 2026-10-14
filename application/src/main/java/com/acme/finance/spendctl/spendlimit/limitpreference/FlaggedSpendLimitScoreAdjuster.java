package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.flags.Registry;

public record FlaggedSpendLimitScoreAdjuster(
        Registry flags,
        String flag,
        double percent) implements SpendLimitScoreAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(SpendLimitScore item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

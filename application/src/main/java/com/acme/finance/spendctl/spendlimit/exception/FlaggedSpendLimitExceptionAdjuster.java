package com.acme.finance.spendctl.spendlimit.exception;

import com.acme.finance.kit.flags.Registry;

public record FlaggedSpendLimitExceptionAdjuster(
        Registry flags,
        String flag,
        double percent) implements SpendLimitExceptionStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(SpendLimitException item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

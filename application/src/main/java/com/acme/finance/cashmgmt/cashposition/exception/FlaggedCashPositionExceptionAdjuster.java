package com.acme.finance.cashmgmt.cashposition.exception;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCashPositionExceptionAdjuster(
        Registry flags,
        String flag,
        double percent) implements CashPositionExceptionStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CashPositionException item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

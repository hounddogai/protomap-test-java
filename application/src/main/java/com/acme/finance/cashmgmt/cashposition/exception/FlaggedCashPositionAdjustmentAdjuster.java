package com.acme.finance.cashmgmt.cashposition.exception;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCashPositionAdjustmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements CashPositionAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CashPositionAdjustment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

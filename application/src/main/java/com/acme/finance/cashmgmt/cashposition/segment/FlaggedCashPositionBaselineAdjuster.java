package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCashPositionBaselineAdjuster(
        Registry flags,
        String flag,
        double percent) implements CashPositionBaselineFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CashPositionBaseline item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

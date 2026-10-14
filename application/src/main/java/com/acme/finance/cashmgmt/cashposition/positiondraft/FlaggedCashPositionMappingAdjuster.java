package com.acme.finance.cashmgmt.cashposition.positiondraft;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCashPositionMappingAdjuster(
        Registry flags,
        String flag,
        double percent) implements CashPositionMappingAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CashPositionMapping item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

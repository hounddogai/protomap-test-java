package com.acme.finance.cashmgmt.cashposition.target;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLenientCashPositionTargetAdjuster(
        Registry flags,
        String flag,
        double percent) implements LenientCashPositionTargetAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LenientCashPositionTarget item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

package com.acme.finance.cashmgmt.cashposition.draft;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLenientCashPositionScoreAdjuster(
        Registry flags,
        String flag,
        double percent) implements LenientCashPositionScoreStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LenientCashPositionScore item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

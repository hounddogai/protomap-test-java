package com.acme.finance.cashmgmt.cashposition.positiondraft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalCashPositionBundleAdjuster(double step) implements RegionalCashPositionBundleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalCashPositionBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}

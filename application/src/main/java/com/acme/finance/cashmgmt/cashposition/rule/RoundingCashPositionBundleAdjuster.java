package com.acme.finance.cashmgmt.cashposition.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCashPositionBundleAdjuster(double step) implements CashPositionBundleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CashPositionBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}

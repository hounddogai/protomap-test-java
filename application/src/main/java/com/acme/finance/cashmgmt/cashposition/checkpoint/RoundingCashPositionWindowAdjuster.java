package com.acme.finance.cashmgmt.cashposition.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCashPositionWindowAdjuster(double step) implements CashPositionWindowModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CashPositionWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}

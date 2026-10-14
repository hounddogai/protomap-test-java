package com.acme.finance.cashmgmt.cashposition.exception;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCashPositionAdjustmentAdjuster(double step) implements CashPositionAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CashPositionAdjustment item, double value) {
        return Numbers.roundTo(value, step);
    }
}

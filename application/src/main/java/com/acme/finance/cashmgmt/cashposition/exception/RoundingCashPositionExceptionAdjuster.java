package com.acme.finance.cashmgmt.cashposition.exception;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCashPositionExceptionAdjuster(double step) implements CashPositionExceptionStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CashPositionException item, double value) {
        return Numbers.roundTo(value, step);
    }
}

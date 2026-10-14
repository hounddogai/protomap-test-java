package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCashPositionTargetAdjuster(double step) implements CashPositionTargetStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CashPositionTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}

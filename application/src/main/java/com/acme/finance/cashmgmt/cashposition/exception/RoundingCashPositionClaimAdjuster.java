package com.acme.finance.cashmgmt.cashposition.exception;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCashPositionClaimAdjuster(double step) implements CashPositionClaimStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CashPositionClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}

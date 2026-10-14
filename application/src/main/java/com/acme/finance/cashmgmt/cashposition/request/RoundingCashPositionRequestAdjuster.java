package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCashPositionRequestAdjuster(double step) implements CashPositionRequestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CashPositionRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}

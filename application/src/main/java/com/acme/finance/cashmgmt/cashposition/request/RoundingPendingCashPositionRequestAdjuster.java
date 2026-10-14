package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingCashPositionRequestAdjuster(double step) implements PendingCashPositionRequestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingCashPositionRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}

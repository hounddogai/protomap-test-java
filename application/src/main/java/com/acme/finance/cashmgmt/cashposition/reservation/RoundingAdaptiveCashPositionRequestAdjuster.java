package com.acme.finance.cashmgmt.cashposition.reservation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveCashPositionRequestAdjuster(double step) implements AdaptiveCashPositionRequestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveCashPositionRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}

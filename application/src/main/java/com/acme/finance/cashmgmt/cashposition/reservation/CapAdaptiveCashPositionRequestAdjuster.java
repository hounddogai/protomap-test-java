package com.acme.finance.cashmgmt.cashposition.reservation;

public record CapAdaptiveCashPositionRequestAdjuster(double cap) implements AdaptiveCashPositionRequestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveCashPositionRequest item, double value) {
        return Math.min(value, cap);
    }
}

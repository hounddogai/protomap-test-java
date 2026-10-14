package com.acme.finance.cashmgmt.cashposition.request;

public record CapPendingCashPositionRequestAdjuster(double cap) implements PendingCashPositionRequestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingCashPositionRequest item, double value) {
        return Math.min(value, cap);
    }
}

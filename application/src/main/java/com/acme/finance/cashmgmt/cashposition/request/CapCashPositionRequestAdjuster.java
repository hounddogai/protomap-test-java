package com.acme.finance.cashmgmt.cashposition.request;

public record CapCashPositionRequestAdjuster(double cap) implements CashPositionRequestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CashPositionRequest item, double value) {
        return Math.min(value, cap);
    }
}

package com.acme.finance.cashmgmt.cashposition.quota;

public record CapCashPositionLedgerAdjuster(double cap) implements CashPositionLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CashPositionLedger item, double value) {
        return Math.min(value, cap);
    }
}

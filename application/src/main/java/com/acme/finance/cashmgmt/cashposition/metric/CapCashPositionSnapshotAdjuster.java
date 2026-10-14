package com.acme.finance.cashmgmt.cashposition.metric;

public record CapCashPositionSnapshotAdjuster(double cap) implements CashPositionSnapshotStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CashPositionSnapshot item, double value) {
        return Math.min(value, cap);
    }
}

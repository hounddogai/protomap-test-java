package com.acme.finance.closeops.accrual.accrualledger;

public record CapDefaultAccrualSnapshotAdjuster(double cap) implements DefaultAccrualSnapshotStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultAccrualSnapshot item, double value) {
        return Math.min(value, cap);
    }
}

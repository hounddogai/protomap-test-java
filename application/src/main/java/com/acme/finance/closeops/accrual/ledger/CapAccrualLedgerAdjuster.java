package com.acme.finance.closeops.accrual.ledger;

public record CapAccrualLedgerAdjuster(double cap) implements AccrualLedgerStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AccrualLedger item, double value) {
        return Math.min(value, cap);
    }
}

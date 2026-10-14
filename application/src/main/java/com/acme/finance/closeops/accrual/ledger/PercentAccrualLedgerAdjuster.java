package com.acme.finance.closeops.accrual.ledger;

public record PercentAccrualLedgerAdjuster(double percent) implements AccrualLedgerStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AccrualLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

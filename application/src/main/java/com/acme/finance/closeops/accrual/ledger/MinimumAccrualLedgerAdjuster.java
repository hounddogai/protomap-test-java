package com.acme.finance.closeops.accrual.ledger;

public record MinimumAccrualLedgerAdjuster(double minimum) implements AccrualLedgerStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AccrualLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

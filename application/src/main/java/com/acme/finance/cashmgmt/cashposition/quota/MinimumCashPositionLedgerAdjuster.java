package com.acme.finance.cashmgmt.cashposition.quota;

public record MinimumCashPositionLedgerAdjuster(double minimum) implements CashPositionLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CashPositionLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

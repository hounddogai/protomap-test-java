package com.acme.finance.cashmgmt.cashposition.quota;

public record PercentCashPositionLedgerAdjuster(double percent) implements CashPositionLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CashPositionLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

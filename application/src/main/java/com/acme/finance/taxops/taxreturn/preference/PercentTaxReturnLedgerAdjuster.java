package com.acme.finance.taxops.taxreturn.preference;

public record PercentTaxReturnLedgerAdjuster(double percent) implements TaxReturnLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxReturnLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

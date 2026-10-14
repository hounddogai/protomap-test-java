package com.acme.finance.taxops.taxreturn.preference;

public record MinimumTaxReturnLedgerAdjuster(double minimum) implements TaxReturnLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxReturnLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

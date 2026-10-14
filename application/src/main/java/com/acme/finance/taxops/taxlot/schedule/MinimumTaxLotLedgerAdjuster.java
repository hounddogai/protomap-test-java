package com.acme.finance.taxops.taxlot.schedule;

public record MinimumTaxLotLedgerAdjuster(double minimum) implements TaxLotLedgerStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxLotLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

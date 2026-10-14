package com.acme.finance.taxops.taxlot.schedule;

public record PercentTaxLotLedgerAdjuster(double percent) implements TaxLotLedgerStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxLotLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

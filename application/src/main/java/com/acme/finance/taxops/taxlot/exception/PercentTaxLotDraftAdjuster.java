package com.acme.finance.taxops.taxlot.exception;

public record PercentTaxLotDraftAdjuster(double percent) implements TaxLotDraftStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxLotDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

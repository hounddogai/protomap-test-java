package com.acme.finance.taxops.taxlot.exception;

public record CapTaxLotDraftAdjuster(double cap) implements TaxLotDraftStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxLotDraft item, double value) {
        return Math.min(value, cap);
    }
}

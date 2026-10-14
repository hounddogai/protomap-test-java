package com.acme.finance.taxops.taxlot.exception;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxLotDraftAdjuster(double step) implements TaxLotDraftStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxLotDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}

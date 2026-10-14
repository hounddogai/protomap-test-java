package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingTaxLotDraftAdjuster(double step) implements PendingTaxLotDraftStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingTaxLotDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}

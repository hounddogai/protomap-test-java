package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveTaxLotDraftAdjuster(double step) implements AdaptiveTaxLotDraftFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveTaxLotDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}

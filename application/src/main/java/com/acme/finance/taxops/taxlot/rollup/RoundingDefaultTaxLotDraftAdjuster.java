package com.acme.finance.taxops.taxlot.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultTaxLotDraftAdjuster(double step) implements DefaultTaxLotDraftModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultTaxLotDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}

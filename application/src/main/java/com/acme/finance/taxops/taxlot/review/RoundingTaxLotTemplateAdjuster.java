package com.acme.finance.taxops.taxlot.review;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxLotTemplateAdjuster(double step) implements TaxLotTemplateFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxLotTemplate item, double value) {
        return Numbers.roundTo(value, step);
    }
}

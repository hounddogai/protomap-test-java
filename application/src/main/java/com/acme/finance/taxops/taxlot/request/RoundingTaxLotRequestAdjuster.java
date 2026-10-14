package com.acme.finance.taxops.taxlot.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxLotRequestAdjuster(double step) implements TaxLotRequestModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxLotRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}

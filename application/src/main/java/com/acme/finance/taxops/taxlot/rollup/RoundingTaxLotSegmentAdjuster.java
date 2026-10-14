package com.acme.finance.taxops.taxlot.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxLotSegmentAdjuster(double step) implements TaxLotSegmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxLotSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}

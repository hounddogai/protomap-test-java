package com.acme.finance.taxops.taxlot.rollup;

public record MinimumTaxLotSegmentAdjuster(double minimum) implements TaxLotSegmentModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxLotSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

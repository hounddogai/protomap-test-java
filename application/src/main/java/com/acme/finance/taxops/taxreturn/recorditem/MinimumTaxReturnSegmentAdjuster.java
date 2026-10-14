package com.acme.finance.taxops.taxreturn.recorditem;

public record MinimumTaxReturnSegmentAdjuster(double minimum) implements TaxReturnSegmentModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxReturnSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

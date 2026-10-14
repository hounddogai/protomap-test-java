package com.acme.finance.taxops.taxreturn.recorditem;

public record PercentTaxReturnSegmentAdjuster(double percent) implements TaxReturnSegmentModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxReturnSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

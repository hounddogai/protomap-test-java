package com.acme.finance.taxops.taxlot.rollup;

public record CapTaxLotSegmentAdjuster(double cap) implements TaxLotSegmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxLotSegment item, double value) {
        return Math.min(value, cap);
    }
}

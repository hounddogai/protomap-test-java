package com.acme.finance.taxops.taxlot.rollup;

public record TaxLotSegmentLimitOffsetAdjuster(double weight) implements TaxLotSegmentModifier {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(TaxLotSegment item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}

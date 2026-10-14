package com.acme.finance.taxops.taxlot.entry;

public record PendingTaxLotSegmentMarginOffsetAdjuster(double weight) implements PendingTaxLotSegmentModifier {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(PendingTaxLotSegment item, double value) {
        return value + item.getMargin() * weight;
    }
}

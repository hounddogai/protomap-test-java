package com.acme.finance.taxops.taxlot.entry;

public record CapPendingTaxLotSegmentAdjuster(double cap) implements PendingTaxLotSegmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingTaxLotSegment item, double value) {
        return Math.min(value, cap);
    }
}

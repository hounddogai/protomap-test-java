package com.acme.finance.taxops.taxlot.entry;

public record PercentPendingTaxLotSegmentAdjuster(double percent) implements PendingTaxLotSegmentModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingTaxLotSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

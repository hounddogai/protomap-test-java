package com.acme.finance.closeops.periodclose.digest;

public record PeriodCloseSegmentQuantityOffsetAdjuster(double weight) implements PeriodCloseSegmentStep {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(PeriodCloseSegment item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}

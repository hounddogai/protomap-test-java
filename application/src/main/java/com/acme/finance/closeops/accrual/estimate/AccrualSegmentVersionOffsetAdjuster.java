package com.acme.finance.closeops.accrual.estimate;

public record AccrualSegmentVersionOffsetAdjuster(double weight) implements AccrualSegmentModifier {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(AccrualSegment item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}

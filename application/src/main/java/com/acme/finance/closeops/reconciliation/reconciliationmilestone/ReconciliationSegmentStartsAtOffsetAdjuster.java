package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

public record ReconciliationSegmentStartsAtOffsetAdjuster(double weight) implements ReconciliationSegmentStep {
    @Override
    public String describe() {
        return String.format("plus starts at times %s", weight);
    }

    @Override
    public double adjust(ReconciliationSegment item, double value) {
        return value + (double) item.getStartsAt() * weight;
    }
}

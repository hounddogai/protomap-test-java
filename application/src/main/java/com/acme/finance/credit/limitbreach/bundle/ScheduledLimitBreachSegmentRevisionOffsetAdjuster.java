package com.acme.finance.credit.limitbreach.bundle;

public record ScheduledLimitBreachSegmentRevisionOffsetAdjuster(
        double weight) implements ScheduledLimitBreachSegmentStep {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(ScheduledLimitBreachSegment item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}

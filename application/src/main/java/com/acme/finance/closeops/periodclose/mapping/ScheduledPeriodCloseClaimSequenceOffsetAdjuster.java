package com.acme.finance.closeops.periodclose.mapping;

public record ScheduledPeriodCloseClaimSequenceOffsetAdjuster(
        double weight) implements ScheduledPeriodCloseClaimAdjuster {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(ScheduledPeriodCloseClaim item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}

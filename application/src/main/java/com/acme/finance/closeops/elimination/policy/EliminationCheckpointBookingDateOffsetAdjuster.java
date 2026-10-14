package com.acme.finance.closeops.elimination.policy;

public record EliminationCheckpointBookingDateOffsetAdjuster(double weight) implements EliminationCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(EliminationCheckpoint item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}

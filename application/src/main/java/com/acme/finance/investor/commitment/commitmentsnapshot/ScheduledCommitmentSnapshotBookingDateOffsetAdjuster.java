package com.acme.finance.investor.commitment.commitmentsnapshot;

public record ScheduledCommitmentSnapshotBookingDateOffsetAdjuster(
        double weight) implements ScheduledCommitmentSnapshotStep {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(ScheduledCommitmentSnapshot item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}

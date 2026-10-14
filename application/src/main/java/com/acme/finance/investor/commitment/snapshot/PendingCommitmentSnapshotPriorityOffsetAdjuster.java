package com.acme.finance.investor.commitment.snapshot;

public record PendingCommitmentSnapshotPriorityOffsetAdjuster(
        double weight) implements PendingCommitmentSnapshotFactor {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(PendingCommitmentSnapshot item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}

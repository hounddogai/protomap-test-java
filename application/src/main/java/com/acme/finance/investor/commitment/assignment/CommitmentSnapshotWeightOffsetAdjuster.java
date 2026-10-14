package com.acme.finance.investor.commitment.assignment;

public record CommitmentSnapshotWeightOffsetAdjuster(double weight) implements CommitmentSnapshotFactor {
    @Override
    public String describe() {
        return String.format("plus weight times %s", weight);
    }

    @Override
    public double adjust(CommitmentSnapshot item, double value) {
        return value + item.getWeight() * weight;
    }
}

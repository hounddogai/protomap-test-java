package com.acme.finance.leasing.lease.checkpoint;

public record LeaseCheckpointAmountOffsetAdjuster(double weight) implements LeaseCheckpointModifier {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(LeaseCheckpoint item, double value) {
        return value + item.getAmount() * weight;
    }
}

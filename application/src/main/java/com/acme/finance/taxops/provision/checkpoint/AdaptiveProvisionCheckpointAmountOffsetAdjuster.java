package com.acme.finance.taxops.provision.checkpoint;

public record AdaptiveProvisionCheckpointAmountOffsetAdjuster(
        double weight) implements AdaptiveProvisionCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(AdaptiveProvisionCheckpoint item, double value) {
        return value + item.getAmount() * weight;
    }
}

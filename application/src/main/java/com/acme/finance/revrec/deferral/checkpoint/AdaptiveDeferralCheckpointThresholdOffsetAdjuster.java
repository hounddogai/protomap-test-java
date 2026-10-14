package com.acme.finance.revrec.deferral.checkpoint;

public record AdaptiveDeferralCheckpointThresholdOffsetAdjuster(
        double weight) implements AdaptiveDeferralCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(AdaptiveDeferralCheckpoint item, double value) {
        return value + item.getThreshold() * weight;
    }
}

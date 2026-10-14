package com.acme.finance.revrec.deferral.checkpoint;

public record CapAdaptiveDeferralCheckpointAdjuster(double cap) implements AdaptiveDeferralCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveDeferralCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}

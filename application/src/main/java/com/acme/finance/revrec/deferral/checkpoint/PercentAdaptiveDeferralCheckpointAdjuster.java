package com.acme.finance.revrec.deferral.checkpoint;

public record PercentAdaptiveDeferralCheckpointAdjuster(double percent) implements AdaptiveDeferralCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveDeferralCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

package com.acme.finance.revrec.deferral.summary;

public record PercentDeferralCheckpointAdjuster(double percent) implements DeferralCheckpointStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DeferralCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

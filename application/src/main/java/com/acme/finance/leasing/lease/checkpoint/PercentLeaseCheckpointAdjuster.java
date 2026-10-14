package com.acme.finance.leasing.lease.checkpoint;

public record PercentLeaseCheckpointAdjuster(double percent) implements LeaseCheckpointModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LeaseCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

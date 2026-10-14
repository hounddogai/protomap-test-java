package com.acme.finance.regreport.attestation.mapping;

public record PercentPendingAttestationCheckpointAdjuster(double percent) implements PendingAttestationCheckpointStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingAttestationCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

package com.acme.finance.regreport.attestation.mapping;

public record CapPendingAttestationCheckpointAdjuster(double cap) implements PendingAttestationCheckpointStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingAttestationCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}

package com.acme.finance.regreport.attestation.mapping;

public record MinimumPendingAttestationCheckpointAdjuster(double minimum) implements PendingAttestationCheckpointStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingAttestationCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

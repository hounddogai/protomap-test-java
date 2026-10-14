package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingAttestationCheckpointAdjuster(double step) implements PendingAttestationCheckpointStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingAttestationCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}

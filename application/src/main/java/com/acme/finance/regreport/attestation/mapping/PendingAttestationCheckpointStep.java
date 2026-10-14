package com.acme.finance.regreport.attestation.mapping;

/** One step of the pending attestation checkpoint calculation. */
public interface PendingAttestationCheckpointStep {
    String describe();

    double adjust(PendingAttestationCheckpoint item, double value);
}

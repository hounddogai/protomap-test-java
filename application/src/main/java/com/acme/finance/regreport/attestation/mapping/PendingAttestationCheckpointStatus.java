package com.acme.finance.regreport.attestation.mapping;

/** Where a pending attestation checkpoint is in its life cycle. */
public enum PendingAttestationCheckpointStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PendingAttestationCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

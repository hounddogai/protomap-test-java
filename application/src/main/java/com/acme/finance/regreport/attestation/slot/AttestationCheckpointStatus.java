package com.acme.finance.regreport.attestation.slot;

/** Where a attestation checkpoint is in its life cycle. */
public enum AttestationCheckpointStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AttestationCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

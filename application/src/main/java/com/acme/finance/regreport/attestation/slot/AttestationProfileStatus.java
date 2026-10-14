package com.acme.finance.regreport.attestation.slot;

/** Where a attestation profile is in its life cycle. */
public enum AttestationProfileStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AttestationProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.regreport.attestation.threshold;

/** Where a attestation bundle is in its life cycle. */
public enum AttestationBundleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AttestationBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.regreport.attestation.threshold;

/** Where a attestation plan is in its life cycle. */
public enum AttestationPlanStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AttestationPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.regreport.attestation.attestationmetric;

/** Where a batched attestation metric is in its life cycle. */
public enum BatchedAttestationMetricStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    BatchedAttestationMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

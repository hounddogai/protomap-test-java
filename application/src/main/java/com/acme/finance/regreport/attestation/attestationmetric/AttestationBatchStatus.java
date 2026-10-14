package com.acme.finance.regreport.attestation.attestationmetric;

/** Where a attestation batch is in its life cycle. */
public enum AttestationBatchStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AttestationBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.regreport.attestation.claim;

/** Where a legacy attestation claim is in its life cycle. */
public enum LegacyAttestationClaimStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LegacyAttestationClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

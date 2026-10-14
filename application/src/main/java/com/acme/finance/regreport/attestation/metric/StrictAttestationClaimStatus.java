package com.acme.finance.regreport.attestation.metric;

/** Where a strict attestation claim is in its life cycle. */
public enum StrictAttestationClaimStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StrictAttestationClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

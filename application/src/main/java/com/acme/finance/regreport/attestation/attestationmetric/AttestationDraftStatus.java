package com.acme.finance.regreport.attestation.attestationmetric;

/** Where a attestation draft is in its life cycle. */
public enum AttestationDraftStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AttestationDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

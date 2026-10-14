package com.acme.finance.regreport.attestation.milestone;

/** Where a attestation digest is in its life cycle. */
public enum AttestationDigestStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AttestationDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.regreport.attestation.allocation;

/** Where a attestation manifest is in its life cycle. */
public enum AttestationManifestStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AttestationManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

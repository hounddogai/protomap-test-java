package com.acme.finance.regreport.attestation.attestationmetric;

/** Where a fallback attestation threshold is in its life cycle. */
public enum FallbackAttestationThresholdStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    FallbackAttestationThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

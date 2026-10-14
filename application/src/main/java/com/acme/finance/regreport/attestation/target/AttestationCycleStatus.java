package com.acme.finance.regreport.attestation.target;

/** Where a attestation cycle is in its life cycle. */
public enum AttestationCycleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AttestationCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

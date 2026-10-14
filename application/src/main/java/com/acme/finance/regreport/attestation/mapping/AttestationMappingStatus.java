package com.acme.finance.regreport.attestation.mapping;

/** Where a attestation mapping is in its life cycle. */
public enum AttestationMappingStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AttestationMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.regreport.attestation.target;

/** Where a global attestation target is in its life cycle. */
public enum GlobalAttestationTargetStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    GlobalAttestationTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.regreport.attestation.preference;

/** Where a attestation preference is in its life cycle. */
public enum AttestationPreferenceStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AttestationPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

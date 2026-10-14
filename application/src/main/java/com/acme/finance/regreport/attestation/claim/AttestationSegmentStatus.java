package com.acme.finance.regreport.attestation.claim;

/** Where a attestation segment is in its life cycle. */
public enum AttestationSegmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AttestationSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

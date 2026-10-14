package com.acme.finance.regreport.attestation.milestone;

/** Where a attestation milestone is in its life cycle. */
public enum AttestationMilestoneStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AttestationMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

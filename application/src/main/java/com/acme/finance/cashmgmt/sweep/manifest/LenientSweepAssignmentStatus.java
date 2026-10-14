package com.acme.finance.cashmgmt.sweep.manifest;

/** Where a lenient sweep assignment is in its life cycle. */
public enum LenientSweepAssignmentStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LenientSweepAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

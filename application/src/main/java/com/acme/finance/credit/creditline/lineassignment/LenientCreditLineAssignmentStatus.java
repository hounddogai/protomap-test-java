package com.acme.finance.credit.creditline.lineassignment;

/** Where a lenient credit line assignment is in its life cycle. */
public enum LenientCreditLineAssignmentStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LenientCreditLineAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

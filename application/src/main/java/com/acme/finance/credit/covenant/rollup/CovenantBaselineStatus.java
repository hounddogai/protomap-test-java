package com.acme.finance.credit.covenant.rollup;

/** Where a covenant baseline is in its life cycle. */
public enum CovenantBaselineStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CovenantBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

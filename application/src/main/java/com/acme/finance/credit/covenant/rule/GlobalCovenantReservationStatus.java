package com.acme.finance.credit.covenant.rule;

/** Where a global covenant reservation is in its life cycle. */
public enum GlobalCovenantReservationStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    GlobalCovenantReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

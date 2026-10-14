package com.acme.finance.investor.nav.recorditem;

/** Where a weighted nav exception is in its life cycle. */
public enum WeightedNavExceptionStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    WeightedNavExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

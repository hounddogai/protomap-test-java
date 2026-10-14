package com.acme.finance.regreport.filing.filingcheckpoint;

/** Where a filing baseline is in its life cycle. */
public enum FilingBaselineStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    FilingBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

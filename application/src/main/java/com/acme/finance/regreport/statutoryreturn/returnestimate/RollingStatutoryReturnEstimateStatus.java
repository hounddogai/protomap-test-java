package com.acme.finance.regreport.statutoryreturn.returnestimate;

/** Where a rolling statutory return estimate is in its life cycle. */
public enum RollingStatutoryReturnEstimateStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RollingStatutoryReturnEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

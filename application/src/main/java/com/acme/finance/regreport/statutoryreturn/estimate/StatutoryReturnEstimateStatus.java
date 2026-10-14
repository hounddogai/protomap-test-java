package com.acme.finance.regreport.statutoryreturn.estimate;

/** Where a statutory return estimate is in its life cycle. */
public enum StatutoryReturnEstimateStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    StatutoryReturnEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

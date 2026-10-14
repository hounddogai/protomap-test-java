package com.acme.finance.regreport.statutoryreturn.returndraft;

/** Where a rolling statutory return summary is in its life cycle. */
public enum RollingStatutoryReturnSummaryStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RollingStatutoryReturnSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

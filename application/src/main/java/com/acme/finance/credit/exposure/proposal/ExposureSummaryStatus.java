package com.acme.finance.credit.exposure.proposal;

/** Where a exposure summary is in its life cycle. */
public enum ExposureSummaryStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ExposureSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

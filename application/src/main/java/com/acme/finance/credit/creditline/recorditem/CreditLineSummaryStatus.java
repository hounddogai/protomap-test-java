package com.acme.finance.credit.creditline.recorditem;

/** Where a credit line summary is in its life cycle. */
public enum CreditLineSummaryStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CreditLineSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

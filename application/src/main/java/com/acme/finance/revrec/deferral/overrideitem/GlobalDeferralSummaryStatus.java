package com.acme.finance.revrec.deferral.overrideitem;

/** Where a global deferral summary is in its life cycle. */
public enum GlobalDeferralSummaryStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    GlobalDeferralSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

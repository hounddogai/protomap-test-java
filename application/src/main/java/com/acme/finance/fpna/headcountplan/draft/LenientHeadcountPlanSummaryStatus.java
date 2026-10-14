package com.acme.finance.fpna.headcountplan.draft;

/** Where a lenient headcount plan summary is in its life cycle. */
public enum LenientHeadcountPlanSummaryStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LenientHeadcountPlanSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

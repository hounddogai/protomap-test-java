package com.acme.finance.fpna.headcountplan.recorditem;

/** Where a headcount plan variance is in its life cycle. */
public enum HeadcountPlanVarianceStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    HeadcountPlanVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

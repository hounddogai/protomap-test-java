package com.acme.finance.fpna.headcountplan.bundle;

/** Where a lenient headcount plan bundle is in its life cycle. */
public enum LenientHeadcountPlanBundleStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LenientHeadcountPlanBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

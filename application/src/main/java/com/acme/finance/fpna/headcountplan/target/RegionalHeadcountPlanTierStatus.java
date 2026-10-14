package com.acme.finance.fpna.headcountplan.target;

/** Where a regional headcount plan tier is in its life cycle. */
public enum RegionalHeadcountPlanTierStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RegionalHeadcountPlanTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

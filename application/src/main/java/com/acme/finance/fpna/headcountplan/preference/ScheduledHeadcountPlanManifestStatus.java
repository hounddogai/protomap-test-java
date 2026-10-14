package com.acme.finance.fpna.headcountplan.preference;

/** Where a scheduled headcount plan manifest is in its life cycle. */
public enum ScheduledHeadcountPlanManifestStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ScheduledHeadcountPlanManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

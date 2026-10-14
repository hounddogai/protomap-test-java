package com.acme.finance.fpna.planversion.versionrollup;

/** Where a legacy plan version rollup is in its life cycle. */
public enum LegacyPlanVersionRollupStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LegacyPlanVersionRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

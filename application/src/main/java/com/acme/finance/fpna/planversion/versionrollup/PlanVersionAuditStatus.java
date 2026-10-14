package com.acme.finance.fpna.planversion.versionrollup;

/** Where a plan version audit is in its life cycle. */
public enum PlanVersionAuditStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PlanVersionAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

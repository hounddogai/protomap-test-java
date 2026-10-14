package com.acme.finance.fpna.headcountplan.assignment;

/** Where a headcount plan audit is in its life cycle. */
public enum HeadcountPlanAuditStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    HeadcountPlanAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.fpna.headcountplan.target;

/** Where a headcount plan rollup is in its life cycle. */
public enum HeadcountPlanRollupStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    HeadcountPlanRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

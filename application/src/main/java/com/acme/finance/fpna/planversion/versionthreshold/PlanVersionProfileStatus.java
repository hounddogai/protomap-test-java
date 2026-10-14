package com.acme.finance.fpna.planversion.versionthreshold;

/** Where a plan version profile is in its life cycle. */
public enum PlanVersionProfileStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PlanVersionProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

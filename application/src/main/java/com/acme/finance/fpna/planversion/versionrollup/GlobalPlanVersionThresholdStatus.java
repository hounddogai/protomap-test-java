package com.acme.finance.fpna.planversion.versionrollup;

/** Where a global plan version threshold is in its life cycle. */
public enum GlobalPlanVersionThresholdStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    GlobalPlanVersionThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

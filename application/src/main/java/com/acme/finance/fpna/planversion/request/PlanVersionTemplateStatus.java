package com.acme.finance.fpna.planversion.request;

/** Where a plan version template is in its life cycle. */
public enum PlanVersionTemplateStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PlanVersionTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

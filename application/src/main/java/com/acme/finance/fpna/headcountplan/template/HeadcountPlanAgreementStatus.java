package com.acme.finance.fpna.headcountplan.template;

/** Where a headcount plan agreement is in its life cycle. */
public enum HeadcountPlanAgreementStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    HeadcountPlanAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

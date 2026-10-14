package com.acme.finance.fpna.planversion.adjustment;

/** Where a plan version agreement is in its life cycle. */
public enum PlanVersionAgreementStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PlanVersionAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

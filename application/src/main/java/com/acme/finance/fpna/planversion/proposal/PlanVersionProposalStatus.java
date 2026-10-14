package com.acme.finance.fpna.planversion.proposal;

/** Where a plan version proposal is in its life cycle. */
public enum PlanVersionProposalStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PlanVersionProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

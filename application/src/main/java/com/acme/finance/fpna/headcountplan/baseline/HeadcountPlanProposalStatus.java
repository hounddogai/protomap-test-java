package com.acme.finance.fpna.headcountplan.baseline;

/** Where a headcount plan proposal is in its life cycle. */
public enum HeadcountPlanProposalStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    HeadcountPlanProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

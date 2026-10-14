package com.acme.finance.spendctl.policybreach.review;

/** Where a strict policy breach claim is in its life cycle. */
public enum StrictPolicyBreachClaimStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    StrictPolicyBreachClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

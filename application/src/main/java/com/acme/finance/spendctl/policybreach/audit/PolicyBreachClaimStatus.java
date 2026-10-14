package com.acme.finance.spendctl.policybreach.audit;

/** Where a policy breach claim is in its life cycle. */
public enum PolicyBreachClaimStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PolicyBreachClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

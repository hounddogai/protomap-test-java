package com.acme.finance.taxops.taxreturn.policy;

/** Where a strict tax return policy is in its life cycle. */
public enum StrictTaxReturnPolicyStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    StrictTaxReturnPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

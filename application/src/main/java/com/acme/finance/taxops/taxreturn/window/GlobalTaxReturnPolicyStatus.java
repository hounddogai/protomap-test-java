package com.acme.finance.taxops.taxreturn.window;

/** Where a global tax return policy is in its life cycle. */
public enum GlobalTaxReturnPolicyStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    GlobalTaxReturnPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

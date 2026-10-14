package com.acme.finance.spendctl.policybreach.baseline;

/** Where a policy breach baseline is in its life cycle. */
public enum PolicyBreachBaselineStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PolicyBreachBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

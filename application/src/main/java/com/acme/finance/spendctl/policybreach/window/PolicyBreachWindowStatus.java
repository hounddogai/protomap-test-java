package com.acme.finance.spendctl.policybreach.window;

/** Where a policy breach window is in its life cycle. */
public enum PolicyBreachWindowStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PolicyBreachWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.spendctl.policybreach.recorditem;

/** Where a rolling policy breach slot is in its life cycle. */
public enum RollingPolicyBreachSlotStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RollingPolicyBreachSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

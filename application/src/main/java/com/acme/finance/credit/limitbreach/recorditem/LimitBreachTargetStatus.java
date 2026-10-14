package com.acme.finance.credit.limitbreach.recorditem;

/** Where a limit breach target is in its life cycle. */
public enum LimitBreachTargetStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LimitBreachTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

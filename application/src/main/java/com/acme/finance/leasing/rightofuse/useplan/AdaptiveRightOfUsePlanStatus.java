package com.acme.finance.leasing.rightofuse.useplan;

/** Where a adaptive right of use plan is in its life cycle. */
public enum AdaptiveRightOfUsePlanStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    AdaptiveRightOfUsePlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

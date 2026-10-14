package com.acme.finance.fpna.driver.snapshot;

/** Where a global driver milestone is in its life cycle. */
public enum GlobalDriverMilestoneStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    GlobalDriverMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

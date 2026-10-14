package com.acme.finance.leasing.rightofuse.proposal;

/** Where a adaptive right of use schedule is in its life cycle. */
public enum AdaptiveRightOfUseScheduleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    AdaptiveRightOfUseScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

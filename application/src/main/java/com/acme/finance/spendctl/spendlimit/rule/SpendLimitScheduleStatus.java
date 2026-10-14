package com.acme.finance.spendctl.spendlimit.rule;

/** Where a spend limit schedule is in its life cycle. */
public enum SpendLimitScheduleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SpendLimitScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

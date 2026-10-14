package com.acme.finance.credit.covenant.template;

/** Where a scheduled covenant entry is in its life cycle. */
public enum ScheduledCovenantEntryStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScheduledCovenantEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

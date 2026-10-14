package com.acme.finance.closeops.elimination.draft;

/** Where a scheduled elimination slot is in its life cycle. */
public enum ScheduledEliminationSlotStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ScheduledEliminationSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

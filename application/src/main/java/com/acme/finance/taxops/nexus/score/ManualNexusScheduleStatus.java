package com.acme.finance.taxops.nexus.score;

/** Where a manual nexus schedule is in its life cycle. */
public enum ManualNexusScheduleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ManualNexusScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

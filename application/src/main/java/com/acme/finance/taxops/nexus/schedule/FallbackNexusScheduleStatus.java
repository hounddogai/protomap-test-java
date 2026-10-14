package com.acme.finance.taxops.nexus.schedule;

/** Where a fallback nexus schedule is in its life cycle. */
public enum FallbackNexusScheduleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    FallbackNexusScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

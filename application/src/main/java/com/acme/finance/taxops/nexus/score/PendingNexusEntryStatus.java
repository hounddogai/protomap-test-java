package com.acme.finance.taxops.nexus.score;

/** Where a pending nexus entry is in its life cycle. */
public enum PendingNexusEntryStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PendingNexusEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

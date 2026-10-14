package com.acme.finance.taxops.nexus.entry;

/** Where a rolling nexus entry is in its life cycle. */
public enum RollingNexusEntryStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RollingNexusEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.taxops.nexus.overrideitem;

/** Where a batched nexus profile is in its life cycle. */
public enum BatchedNexusProfileStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    BatchedNexusProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

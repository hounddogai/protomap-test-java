package com.acme.finance.taxops.provision.group;

/** Where a provision entry is in its life cycle. */
public enum ProvisionEntryStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ProvisionEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

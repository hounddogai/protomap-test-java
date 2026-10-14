package com.acme.finance.taxops.nexus.recorditem;

/** Where a default nexus batch is in its life cycle. */
public enum DefaultNexusBatchStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DefaultNexusBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

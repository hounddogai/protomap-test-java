package com.acme.finance.taxops.nexus.adjustment;

/** Where a rolling nexus mapping is in its life cycle. */
public enum RollingNexusMappingStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RollingNexusMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

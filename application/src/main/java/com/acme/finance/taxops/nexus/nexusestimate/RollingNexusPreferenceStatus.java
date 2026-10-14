package com.acme.finance.taxops.nexus.nexusestimate;

/** Where a rolling nexus preference is in its life cycle. */
public enum RollingNexusPreferenceStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RollingNexusPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

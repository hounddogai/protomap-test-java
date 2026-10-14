package com.acme.finance.taxops.nexus.target;

/** Where a manual nexus window is in its life cycle. */
public enum ManualNexusWindowStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ManualNexusWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

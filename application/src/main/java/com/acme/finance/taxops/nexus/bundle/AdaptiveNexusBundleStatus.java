package com.acme.finance.taxops.nexus.bundle;

/** Where a adaptive nexus bundle is in its life cycle. */
public enum AdaptiveNexusBundleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AdaptiveNexusBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

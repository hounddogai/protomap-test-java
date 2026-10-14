package com.acme.finance.closeops.elimination.threshold;

/** Where a fallback elimination manifest is in its life cycle. */
public enum FallbackEliminationManifestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    FallbackEliminationManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

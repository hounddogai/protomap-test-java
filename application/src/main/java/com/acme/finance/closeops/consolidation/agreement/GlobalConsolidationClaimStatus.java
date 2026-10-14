package com.acme.finance.closeops.consolidation.agreement;

/** Where a global consolidation claim is in its life cycle. */
public enum GlobalConsolidationClaimStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    GlobalConsolidationClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

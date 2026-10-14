package com.acme.finance.closeops.reconciliation.group;

/** Where a fallback reconciliation group is in its life cycle. */
public enum FallbackReconciliationGroupStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    FallbackReconciliationGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

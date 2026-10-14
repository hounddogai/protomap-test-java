package com.acme.finance.cashmgmt.cashposition.positiondraft;

/** Where a global cash position draft is in its life cycle. */
public enum GlobalCashPositionDraftStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    GlobalCashPositionDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

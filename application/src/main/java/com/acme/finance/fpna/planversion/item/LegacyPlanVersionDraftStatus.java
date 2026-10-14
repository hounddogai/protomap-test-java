package com.acme.finance.fpna.planversion.item;

/** Where a legacy plan version draft is in its life cycle. */
public enum LegacyPlanVersionDraftStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LegacyPlanVersionDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.fpna.planversion.preference;

/** Where a global plan version preference is in its life cycle. */
public enum GlobalPlanVersionPreferenceStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    GlobalPlanVersionPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

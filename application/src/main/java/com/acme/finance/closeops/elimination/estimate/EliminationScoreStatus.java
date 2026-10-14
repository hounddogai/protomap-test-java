package com.acme.finance.closeops.elimination.estimate;

/** Where a elimination score is in its life cycle. */
public enum EliminationScoreStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    EliminationScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

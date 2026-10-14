package com.acme.finance.regreport.statutoryreturn.variance;

/** Where a pending statutory return score is in its life cycle. */
public enum PendingStatutoryReturnScoreStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PendingStatutoryReturnScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

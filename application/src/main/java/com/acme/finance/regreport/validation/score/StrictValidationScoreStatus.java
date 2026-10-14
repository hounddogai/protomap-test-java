package com.acme.finance.regreport.validation.score;

/** Where a strict validation score is in its life cycle. */
public enum StrictValidationScoreStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StrictValidationScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

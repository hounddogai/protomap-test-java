package com.acme.finance.regreport.filing.ledger;

/** Where a primary filing score is in its life cycle. */
public enum PrimaryFilingScoreStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PrimaryFilingScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

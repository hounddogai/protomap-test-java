package com.acme.finance.spendctl.policybreach.ledger;

/** Where a policy breach score is in its life cycle. */
public enum PolicyBreachScoreStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PolicyBreachScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

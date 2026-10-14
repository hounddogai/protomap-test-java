package com.acme.finance.spendctl.policybreach.adjustment;

/** Where a policy breach digest is in its life cycle. */
public enum PolicyBreachDigestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PolicyBreachDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

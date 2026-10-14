package com.acme.finance.credit.creditline.linemilestone;

/** Where a primary credit line profile is in its life cycle. */
public enum PrimaryCreditLineProfileStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PrimaryCreditLineProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

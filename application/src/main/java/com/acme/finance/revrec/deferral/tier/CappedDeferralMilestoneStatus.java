package com.acme.finance.revrec.deferral.tier;

/** Where a capped deferral milestone is in its life cycle. */
public enum CappedDeferralMilestoneStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CappedDeferralMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.credit.rating.budget;

/** Where a rating milestone is in its life cycle. */
public enum RatingMilestoneStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RatingMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

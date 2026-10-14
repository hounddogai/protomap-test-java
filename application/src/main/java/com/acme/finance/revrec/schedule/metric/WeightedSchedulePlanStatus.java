package com.acme.finance.revrec.schedule.metric;

/** Where a weighted schedule plan is in its life cycle. */
public enum WeightedSchedulePlanStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    WeightedSchedulePlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.credit.limitbreach.metric;

/** Where a limit breach metric is in its life cycle. */
public enum LimitBreachMetricStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LimitBreachMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

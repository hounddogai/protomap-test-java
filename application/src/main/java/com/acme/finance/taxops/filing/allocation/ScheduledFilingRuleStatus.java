package com.acme.finance.taxops.filing.allocation;

/** Where a scheduled filing rule is in its life cycle. */
public enum ScheduledFilingRuleStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ScheduledFilingRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

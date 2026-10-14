package com.acme.finance.leasing.lease.rule;

/** Where a default lease rule is in its life cycle. */
public enum DefaultLeaseRuleStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    DefaultLeaseRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

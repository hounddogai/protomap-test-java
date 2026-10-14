package com.acme.finance.spendctl.policybreach.baseline;

/** Where a fallback policy breach record is in its life cycle. */
public enum FallbackPolicyBreachRecordStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    FallbackPolicyBreachRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

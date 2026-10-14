package com.acme.finance.taxops.filing.recorditem;

/** Where a lenient filing rule is in its life cycle. */
public enum LenientFilingRuleStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LenientFilingRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

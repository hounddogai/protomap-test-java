package com.acme.finance.taxops.withholding.milestone;

/** Where a regional withholding rule is in its life cycle. */
public enum RegionalWithholdingRuleStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RegionalWithholdingRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

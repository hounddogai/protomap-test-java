package com.acme.finance.spendctl.policybreach.rollup;

/** Where a manual policy breach record is in its life cycle. */
public enum ManualPolicyBreachRecordStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ManualPolicyBreachRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

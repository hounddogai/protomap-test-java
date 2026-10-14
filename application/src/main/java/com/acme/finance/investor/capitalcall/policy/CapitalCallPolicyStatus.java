package com.acme.finance.investor.capitalcall.policy;

/** Where a capital call policy is in its life cycle. */
public enum CapitalCallPolicyStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CapitalCallPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

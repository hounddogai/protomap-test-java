package com.acme.finance.investor.nav.preference;

/** Where a regional nav policy is in its life cycle. */
public enum RegionalNavPolicyStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RegionalNavPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

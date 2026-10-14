package com.acme.finance.leasing.amortization.policy;

/** Where a regional amortization profile is in its life cycle. */
public enum RegionalAmortizationProfileStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RegionalAmortizationProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

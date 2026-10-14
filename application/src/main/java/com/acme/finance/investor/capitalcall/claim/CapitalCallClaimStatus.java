package com.acme.finance.investor.capitalcall.claim;

/** Where a capital call claim is in its life cycle. */
public enum CapitalCallClaimStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CapitalCallClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

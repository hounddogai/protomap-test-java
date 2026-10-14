package com.acme.finance.credit.covenant.covenantclaim;

/** Where a weighted covenant claim is in its life cycle. */
public enum WeightedCovenantClaimStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    WeightedCovenantClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

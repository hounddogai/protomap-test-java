package com.acme.finance.fpna.variance.target;

/** Where a tiered variance policy is in its life cycle. */
public enum TieredVariancePolicyStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    TieredVariancePolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

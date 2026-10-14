package com.acme.finance.investor.distribution.manifest;

/** Where a distribution audit is in its life cycle. */
public enum DistributionAuditStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DistributionAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

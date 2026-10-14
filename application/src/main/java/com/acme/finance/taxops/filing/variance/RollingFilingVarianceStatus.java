package com.acme.finance.taxops.filing.variance;

/** Where a rolling filing variance is in its life cycle. */
public enum RollingFilingVarianceStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RollingFilingVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

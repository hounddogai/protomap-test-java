package com.acme.finance.credit.exposure.audit;

/** Where a exposure audit is in its life cycle. */
public enum ExposureAuditStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ExposureAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

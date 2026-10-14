package com.acme.finance.credit.creditline.lineassignment;

/** Where a credit line estimate is in its life cycle. */
public enum CreditLineEstimateStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CreditLineEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

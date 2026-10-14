package com.acme.finance.leasing.amortization.notice;

/** Where a pending amortization variance is in its life cycle. */
public enum PendingAmortizationVarianceStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PendingAmortizationVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

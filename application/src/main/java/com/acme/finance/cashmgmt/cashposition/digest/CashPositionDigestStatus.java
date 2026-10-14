package com.acme.finance.cashmgmt.cashposition.digest;

/** Where a cash position digest is in its life cycle. */
public enum CashPositionDigestStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CashPositionDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

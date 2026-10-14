package com.acme.finance.cashmgmt.cashposition.positionquota;

/** Where a fallback cash position quota is in its life cycle. */
public enum FallbackCashPositionQuotaStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    FallbackCashPositionQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.closeops.accrual.digest;

/** Where a lenient accrual digest is in its life cycle. */
public enum LenientAccrualDigestStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LenientAccrualDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

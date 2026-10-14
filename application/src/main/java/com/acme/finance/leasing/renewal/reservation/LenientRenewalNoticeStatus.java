package com.acme.finance.leasing.renewal.reservation;

/** Where a lenient renewal notice is in its life cycle. */
public enum LenientRenewalNoticeStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LenientRenewalNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

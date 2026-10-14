package com.acme.finance.leasing.renewal.exception;

/** Where a lenient renewal profile is in its life cycle. */
public enum LenientRenewalProfileStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LenientRenewalProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

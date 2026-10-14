package com.acme.finance.taxops.withholding.review;

/** Where a global withholding digest is in its life cycle. */
public enum GlobalWithholdingDigestStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    GlobalWithholdingDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

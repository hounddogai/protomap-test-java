package com.acme.finance.taxops.withholding.slot;

/** Where a fallback withholding exception is in its life cycle. */
public enum FallbackWithholdingExceptionStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    FallbackWithholdingExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

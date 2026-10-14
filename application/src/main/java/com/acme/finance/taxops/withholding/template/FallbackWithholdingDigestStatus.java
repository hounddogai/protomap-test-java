package com.acme.finance.taxops.withholding.template;

/** Where a fallback withholding digest is in its life cycle. */
public enum FallbackWithholdingDigestStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    FallbackWithholdingDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

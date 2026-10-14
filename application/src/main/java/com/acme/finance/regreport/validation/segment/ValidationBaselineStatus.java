package com.acme.finance.regreport.validation.segment;

/** Where a validation baseline is in its life cycle. */
public enum ValidationBaselineStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ValidationBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

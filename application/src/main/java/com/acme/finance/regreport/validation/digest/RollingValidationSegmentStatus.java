package com.acme.finance.regreport.validation.digest;

/** Where a rolling validation segment is in its life cycle. */
public enum RollingValidationSegmentStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RollingValidationSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.regreport.validation.request;

/** Where a rolling validation mapping is in its life cycle. */
public enum RollingValidationMappingStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RollingValidationMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

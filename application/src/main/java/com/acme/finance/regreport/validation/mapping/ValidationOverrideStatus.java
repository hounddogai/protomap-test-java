package com.acme.finance.regreport.validation.mapping;

/** Where a validation override is in its life cycle. */
public enum ValidationOverrideStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ValidationOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

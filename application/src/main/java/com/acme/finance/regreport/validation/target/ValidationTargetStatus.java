package com.acme.finance.regreport.validation.target;

/** Where a validation target is in its life cycle. */
public enum ValidationTargetStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ValidationTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

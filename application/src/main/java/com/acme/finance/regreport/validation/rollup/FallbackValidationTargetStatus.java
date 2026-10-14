package com.acme.finance.regreport.validation.rollup;

/** Where a fallback validation target is in its life cycle. */
public enum FallbackValidationTargetStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    FallbackValidationTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

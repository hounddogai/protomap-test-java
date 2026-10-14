package com.acme.finance.regreport.validation.budget;

/** Where a legacy validation threshold is in its life cycle. */
public enum LegacyValidationThresholdStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LegacyValidationThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

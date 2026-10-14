package com.acme.finance.taxops.withholding.manifest;

/** Where a adaptive withholding threshold is in its life cycle. */
public enum AdaptiveWithholdingThresholdStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    AdaptiveWithholdingThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

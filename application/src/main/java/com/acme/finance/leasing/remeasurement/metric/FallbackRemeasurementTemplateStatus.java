package com.acme.finance.leasing.remeasurement.metric;

/** Where a fallback remeasurement template is in its life cycle. */
public enum FallbackRemeasurementTemplateStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    FallbackRemeasurementTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

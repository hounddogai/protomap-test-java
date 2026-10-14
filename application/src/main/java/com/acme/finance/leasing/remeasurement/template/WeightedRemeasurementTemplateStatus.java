package com.acme.finance.leasing.remeasurement.template;

/** Where a weighted remeasurement template is in its life cycle. */
public enum WeightedRemeasurementTemplateStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    WeightedRemeasurementTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

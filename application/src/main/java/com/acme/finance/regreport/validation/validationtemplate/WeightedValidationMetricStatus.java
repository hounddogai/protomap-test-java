package com.acme.finance.regreport.validation.validationtemplate;

/** Where a weighted validation metric is in its life cycle. */
public enum WeightedValidationMetricStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    WeightedValidationMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

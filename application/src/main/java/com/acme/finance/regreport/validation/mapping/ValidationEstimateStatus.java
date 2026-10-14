package com.acme.finance.regreport.validation.mapping;

/** Where a validation estimate is in its life cycle. */
public enum ValidationEstimateStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ValidationEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

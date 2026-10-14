package com.acme.finance.leasing.remeasurement.template;

/** Where a lenient remeasurement window is in its life cycle. */
public enum LenientRemeasurementWindowStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LenientRemeasurementWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

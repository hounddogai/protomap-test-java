package com.acme.finance.taxops.withholding.slot;

/** Where a rolling withholding threshold is in its life cycle. */
public enum RollingWithholdingThresholdStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RollingWithholdingThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

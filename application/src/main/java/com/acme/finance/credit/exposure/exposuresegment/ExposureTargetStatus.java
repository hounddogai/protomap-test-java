package com.acme.finance.credit.exposure.exposuresegment;

/** Where a exposure target is in its life cycle. */
public enum ExposureTargetStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ExposureTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

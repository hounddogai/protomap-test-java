package com.acme.finance.regreport.validation.policy;

/** Where a tiered validation segment is in its life cycle. */
public enum TieredValidationSegmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    TieredValidationSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

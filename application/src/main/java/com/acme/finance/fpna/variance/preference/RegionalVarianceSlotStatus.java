package com.acme.finance.fpna.variance.preference;

/** Where a regional variance slot is in its life cycle. */
public enum RegionalVarianceSlotStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RegionalVarianceSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

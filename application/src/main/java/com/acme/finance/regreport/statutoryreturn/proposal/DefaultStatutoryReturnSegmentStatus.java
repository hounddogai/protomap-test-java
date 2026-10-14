package com.acme.finance.regreport.statutoryreturn.proposal;

/** Where a default statutory return segment is in its life cycle. */
public enum DefaultStatutoryReturnSegmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    DefaultStatutoryReturnSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.regreport.filing.baseline;

/** Where a lenient filing group is in its life cycle. */
public enum LenientFilingGroupStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LenientFilingGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

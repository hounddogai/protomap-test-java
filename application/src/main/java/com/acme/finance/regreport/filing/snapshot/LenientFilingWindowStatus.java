package com.acme.finance.regreport.filing.snapshot;

/** Where a lenient filing window is in its life cycle. */
public enum LenientFilingWindowStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LenientFilingWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

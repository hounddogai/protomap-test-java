package com.acme.finance.investor.allocation.window;

/** Where a allocation window is in its life cycle. */
public enum AllocationWindowStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AllocationWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

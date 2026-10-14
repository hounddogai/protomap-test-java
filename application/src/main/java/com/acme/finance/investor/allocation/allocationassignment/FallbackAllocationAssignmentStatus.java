package com.acme.finance.investor.allocation.allocationassignment;

/** Where a fallback allocation assignment is in its life cycle. */
public enum FallbackAllocationAssignmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    FallbackAllocationAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

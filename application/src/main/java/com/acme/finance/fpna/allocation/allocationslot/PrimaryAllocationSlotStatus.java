package com.acme.finance.fpna.allocation.allocationslot;

/** Where a primary allocation slot is in its life cycle. */
public enum PrimaryAllocationSlotStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PrimaryAllocationSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

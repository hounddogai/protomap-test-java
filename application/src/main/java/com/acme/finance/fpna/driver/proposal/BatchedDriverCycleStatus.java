package com.acme.finance.fpna.driver.proposal;

/** Where a batched driver cycle is in its life cycle. */
public enum BatchedDriverCycleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    BatchedDriverCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

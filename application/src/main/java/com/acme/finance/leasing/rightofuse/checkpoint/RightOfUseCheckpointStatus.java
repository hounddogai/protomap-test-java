package com.acme.finance.leasing.rightofuse.checkpoint;

/** Where a right of use checkpoint is in its life cycle. */
public enum RightOfUseCheckpointStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RightOfUseCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

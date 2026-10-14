package com.acme.finance.leasing.rightofuse.checkpoint;

/** Where a pending right of use allocation is in its life cycle. */
public enum PendingRightOfUseAllocationStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PendingRightOfUseAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

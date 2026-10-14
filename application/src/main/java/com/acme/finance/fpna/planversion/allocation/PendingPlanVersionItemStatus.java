package com.acme.finance.fpna.planversion.allocation;

/** Where a pending plan version item is in its life cycle. */
public enum PendingPlanVersionItemStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PendingPlanVersionItemStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.investor.allocation.allocationvariance;

/** Where a strict allocation cycle is in its life cycle. */
public enum StrictAllocationCycleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    StrictAllocationCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

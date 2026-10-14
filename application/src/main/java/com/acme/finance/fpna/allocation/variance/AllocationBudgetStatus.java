package com.acme.finance.fpna.allocation.variance;

/** Where a allocation budget is in its life cycle. */
public enum AllocationBudgetStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    AllocationBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

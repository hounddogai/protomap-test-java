package com.acme.finance.fpna.planversion.adjustment;

/** Where a plan version adjustment is in its life cycle. */
public enum PlanVersionAdjustmentStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PlanVersionAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

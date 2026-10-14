package com.acme.finance.fpna.planversion.rollup;

/** Where a plan version assignment is in its life cycle. */
public enum PlanVersionAssignmentStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PlanVersionAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

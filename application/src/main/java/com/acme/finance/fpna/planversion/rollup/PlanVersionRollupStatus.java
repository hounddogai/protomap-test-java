package com.acme.finance.fpna.planversion.rollup;

/** Where a plan version rollup is in its life cycle. */
public enum PlanVersionRollupStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PlanVersionRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.fpna.planversion.slot;

/** Where a scheduled plan version rollup is in its life cycle. */
public enum ScheduledPlanVersionRollupStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ScheduledPlanVersionRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

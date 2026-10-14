package com.acme.finance.fpna.headcountplan.target;

/** Where a scheduled headcount plan metric is in its life cycle. */
public enum ScheduledHeadcountPlanMetricStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ScheduledHeadcountPlanMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

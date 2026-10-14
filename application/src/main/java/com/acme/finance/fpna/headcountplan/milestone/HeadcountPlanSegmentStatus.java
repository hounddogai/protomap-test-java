package com.acme.finance.fpna.headcountplan.milestone;

/** Where a headcount plan segment is in its life cycle. */
public enum HeadcountPlanSegmentStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    HeadcountPlanSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

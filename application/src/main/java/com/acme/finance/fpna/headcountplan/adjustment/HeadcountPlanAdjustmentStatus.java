package com.acme.finance.fpna.headcountplan.adjustment;

/** Where a headcount plan adjustment is in its life cycle. */
public enum HeadcountPlanAdjustmentStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    HeadcountPlanAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

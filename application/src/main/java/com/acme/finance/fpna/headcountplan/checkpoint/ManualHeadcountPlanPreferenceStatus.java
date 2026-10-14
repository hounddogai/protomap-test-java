package com.acme.finance.fpna.headcountplan.checkpoint;

/** Where a manual headcount plan preference is in its life cycle. */
public enum ManualHeadcountPlanPreferenceStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ManualHeadcountPlanPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

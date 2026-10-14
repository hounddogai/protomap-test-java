package com.acme.finance.fpna.planversion.item;

/** Where a plan version tier is in its life cycle. */
public enum PlanVersionTierStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PlanVersionTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

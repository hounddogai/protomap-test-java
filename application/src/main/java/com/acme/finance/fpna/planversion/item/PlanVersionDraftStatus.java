package com.acme.finance.fpna.planversion.item;

/** Where a plan version draft is in its life cycle. */
public enum PlanVersionDraftStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PlanVersionDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

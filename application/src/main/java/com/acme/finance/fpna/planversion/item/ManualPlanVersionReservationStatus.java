package com.acme.finance.fpna.planversion.item;

/** Where a manual plan version reservation is in its life cycle. */
public enum ManualPlanVersionReservationStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ManualPlanVersionReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

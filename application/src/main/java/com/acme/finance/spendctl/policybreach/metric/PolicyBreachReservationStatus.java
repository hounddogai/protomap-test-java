package com.acme.finance.spendctl.policybreach.metric;

/** Where a policy breach reservation is in its life cycle. */
public enum PolicyBreachReservationStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PolicyBreachReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

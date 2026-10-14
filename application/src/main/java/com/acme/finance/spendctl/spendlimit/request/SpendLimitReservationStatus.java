package com.acme.finance.spendctl.spendlimit.request;

/** Where a spend limit reservation is in its life cycle. */
public enum SpendLimitReservationStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SpendLimitReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

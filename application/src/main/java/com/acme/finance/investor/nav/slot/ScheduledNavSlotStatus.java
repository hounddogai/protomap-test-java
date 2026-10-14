package com.acme.finance.investor.nav.slot;

/** Where a scheduled nav slot is in its life cycle. */
public enum ScheduledNavSlotStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ScheduledNavSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

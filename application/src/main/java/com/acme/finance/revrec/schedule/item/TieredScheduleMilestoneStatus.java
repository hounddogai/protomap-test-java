package com.acme.finance.revrec.schedule.item;

/** Where a tiered schedule milestone is in its life cycle. */
public enum TieredScheduleMilestoneStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    TieredScheduleMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

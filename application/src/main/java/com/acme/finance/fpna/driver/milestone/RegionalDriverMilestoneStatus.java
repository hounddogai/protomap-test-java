package com.acme.finance.fpna.driver.milestone;

/** Where a regional driver milestone is in its life cycle. */
public enum RegionalDriverMilestoneStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RegionalDriverMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

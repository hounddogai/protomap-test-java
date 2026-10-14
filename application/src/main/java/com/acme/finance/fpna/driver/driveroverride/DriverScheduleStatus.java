package com.acme.finance.fpna.driver.driveroverride;

/** Where a driver schedule is in its life cycle. */
public enum DriverScheduleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    DriverScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

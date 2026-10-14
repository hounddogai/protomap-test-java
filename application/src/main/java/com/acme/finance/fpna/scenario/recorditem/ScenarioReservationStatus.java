package com.acme.finance.fpna.scenario.recorditem;

/** Where a scenario reservation is in its life cycle. */
public enum ScenarioReservationStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ScenarioReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

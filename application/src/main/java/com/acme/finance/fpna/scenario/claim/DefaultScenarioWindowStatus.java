package com.acme.finance.fpna.scenario.claim;

/** Where a default scenario window is in its life cycle. */
public enum DefaultScenarioWindowStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    DefaultScenarioWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

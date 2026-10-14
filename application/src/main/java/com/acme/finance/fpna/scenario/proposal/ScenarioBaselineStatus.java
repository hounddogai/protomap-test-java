package com.acme.finance.fpna.scenario.proposal;

/** Where a scenario baseline is in its life cycle. */
public enum ScenarioBaselineStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ScenarioBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

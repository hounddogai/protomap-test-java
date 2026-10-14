package com.acme.finance.fpna.scenario.scenarioaudit;

/** Where a default scenario schedule is in its life cycle. */
public enum DefaultScenarioScheduleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    DefaultScenarioScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

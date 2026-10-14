package com.acme.finance.fpna.scenario.recorditem;

/** Where a scenario plan is in its life cycle. */
public enum ScenarioPlanStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ScenarioPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

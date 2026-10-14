package com.acme.finance.fpna.scenario.estimate;

/** Where a scenario quota is in its life cycle. */
public enum ScenarioQuotaStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ScenarioQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

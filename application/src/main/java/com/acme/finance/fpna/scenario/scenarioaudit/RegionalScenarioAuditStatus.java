package com.acme.finance.fpna.scenario.scenarioaudit;

/** Where a regional scenario audit is in its life cycle. */
public enum RegionalScenarioAuditStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RegionalScenarioAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

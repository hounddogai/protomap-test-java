package com.acme.finance.fpna.scenario.notice;

/** Where a manual scenario notice is in its life cycle. */
public enum ManualScenarioNoticeStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ManualScenarioNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

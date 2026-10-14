package com.acme.finance.fpna.scenario.mapping;

/** Where a rolling scenario notice is in its life cycle. */
public enum RollingScenarioNoticeStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RollingScenarioNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

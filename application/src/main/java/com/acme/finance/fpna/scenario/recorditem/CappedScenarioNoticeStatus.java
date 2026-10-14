package com.acme.finance.fpna.scenario.recorditem;

/** Where a capped scenario notice is in its life cycle. */
public enum CappedScenarioNoticeStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CappedScenarioNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.fpna.scenario.bundle;

/** Where a scenario bundle is in its life cycle. */
public enum ScenarioBundleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ScenarioBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.fpna.scenario.scenariobundle;

/** Where a lenient scenario bundle is in its life cycle. */
public enum LenientScenarioBundleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LenientScenarioBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

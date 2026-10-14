package com.acme.finance.fpna.scenario.draft;

/** Where a rolling scenario bundle is in its life cycle. */
public enum RollingScenarioBundleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RollingScenarioBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

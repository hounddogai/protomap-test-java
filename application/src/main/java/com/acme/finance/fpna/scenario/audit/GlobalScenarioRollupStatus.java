package com.acme.finance.fpna.scenario.audit;

/** Where a global scenario rollup is in its life cycle. */
public enum GlobalScenarioRollupStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    GlobalScenarioRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

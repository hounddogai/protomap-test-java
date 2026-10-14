package com.acme.finance.fpna.scenario.slot;

/** Where a seasonal scenario slot is in its life cycle. */
public enum SeasonalScenarioSlotStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SeasonalScenarioSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

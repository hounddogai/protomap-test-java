package com.acme.finance.fpna.scenario.slot;

/** Where a default scenario proposal is in its life cycle. */
public enum DefaultScenarioProposalStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DefaultScenarioProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

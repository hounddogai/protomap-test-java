package com.acme.finance.fpna.scenario.proposal;

/** Where a regional scenario proposal is in its life cycle. */
public enum RegionalScenarioProposalStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RegionalScenarioProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

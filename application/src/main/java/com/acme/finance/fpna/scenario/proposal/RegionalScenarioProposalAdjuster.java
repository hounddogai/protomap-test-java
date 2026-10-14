package com.acme.finance.fpna.scenario.proposal;

/** One step of the regional scenario proposal calculation. */
public interface RegionalScenarioProposalAdjuster {
    String describe();

    double adjust(RegionalScenarioProposal item, double value);
}

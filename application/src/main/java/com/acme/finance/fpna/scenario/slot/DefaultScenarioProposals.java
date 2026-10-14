package com.acme.finance.fpna.scenario.slot;

public final class DefaultScenarioProposals {
    private DefaultScenarioProposals() {}

    /** Starts a default scenario proposal in status created. */
    public static DefaultScenarioProposal newDefaultScenarioProposal(String code, String title) {
        return new DefaultScenarioProposal(code, title, "", 0, 0, DefaultScenarioProposalStatus.CREATED);
    }
}

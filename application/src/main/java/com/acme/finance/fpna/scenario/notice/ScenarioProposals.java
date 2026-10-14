package com.acme.finance.fpna.scenario.notice;

public final class ScenarioProposals {
    private ScenarioProposals() {}

    /** Starts a scenario proposal in status planned. */
    public static ScenarioProposal newScenarioProposal(String code, String name) {
        return new ScenarioProposal(code, name, 0.0, 0, 0.0, 0, "", 0, ScenarioProposalStatus.PLANNED);
    }
}

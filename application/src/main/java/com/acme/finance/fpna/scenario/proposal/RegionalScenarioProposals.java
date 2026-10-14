package com.acme.finance.fpna.scenario.proposal;

import java.util.HashMap;

public final class RegionalScenarioProposals {
    private RegionalScenarioProposals() {}

    /** Starts a regional scenario proposal in status created. */
    public static RegionalScenarioProposal newRegionalScenarioProposal(String code, String title) {
        return new RegionalScenarioProposal(
                code,
                title,
                0,
                new HashMap<>(),
                "",
                0,
                "",
                0.0,
                RegionalScenarioProposalStatus.CREATED);
    }
}

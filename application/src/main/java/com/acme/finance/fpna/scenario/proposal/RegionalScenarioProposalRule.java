package com.acme.finance.fpna.scenario.proposal;

import java.util.List;

/** A rule a regional scenario proposal must pass. Check returns its problems, or none. */
public interface RegionalScenarioProposalRule {
    List<String> check(RegionalScenarioProposal item);
}

package com.acme.finance.fpna.scenario.slot;

import java.util.List;

/** A rule a default scenario proposal must pass. Check returns its problems, or none. */
public interface DefaultScenarioProposalRule {
    List<String> check(DefaultScenarioProposal item);
}

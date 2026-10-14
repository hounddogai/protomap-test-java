package com.acme.finance.fpna.scenario.notice;

import java.util.List;

/** A rule a scenario proposal must pass. Check returns its problems, or none. */
public interface ScenarioProposalRule {
    List<String> check(ScenarioProposal item);
}

package com.acme.finance.fpna.scenario.claim;

import java.util.List;

/** A rule a capped scenario milestone must pass. Check returns its problems, or none. */
public interface CappedScenarioMilestoneRule {
    List<String> check(CappedScenarioMilestone item);
}

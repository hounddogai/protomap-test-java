package com.acme.finance.fpna.scenario.milestone;

import java.util.List;

/** A rule a rolling scenario milestone must pass. Check returns its problems, or none. */
public interface RollingScenarioMilestoneRule {
    List<String> check(RollingScenarioMilestone item);
}

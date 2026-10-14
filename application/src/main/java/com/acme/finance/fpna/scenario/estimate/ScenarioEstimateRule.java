package com.acme.finance.fpna.scenario.estimate;

import java.util.List;

/** A rule a scenario estimate must pass. Check returns its problems, or none. */
public interface ScenarioEstimateRule {
    List<String> check(ScenarioEstimate item);
}

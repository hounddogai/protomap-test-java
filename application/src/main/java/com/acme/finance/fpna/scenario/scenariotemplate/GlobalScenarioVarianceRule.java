package com.acme.finance.fpna.scenario.scenariotemplate;

import java.util.List;

/** A rule a global scenario variance must pass. Check returns its problems, or none. */
public interface GlobalScenarioVarianceRule {
    List<String> check(GlobalScenarioVariance item);
}

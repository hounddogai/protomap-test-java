package com.acme.finance.fpna.scenario.variance;

import java.util.List;

/** A rule a scenario variance must pass. Check returns its problems, or none. */
public interface ScenarioVarianceRule {
    List<String> check(ScenarioVariance item);
}

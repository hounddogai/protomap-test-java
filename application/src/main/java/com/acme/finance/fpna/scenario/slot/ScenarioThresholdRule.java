package com.acme.finance.fpna.scenario.slot;

import java.util.List;

/** A rule a scenario threshold must pass. Check returns its problems, or none. */
public interface ScenarioThresholdRule {
    List<String> check(ScenarioThreshold item);
}

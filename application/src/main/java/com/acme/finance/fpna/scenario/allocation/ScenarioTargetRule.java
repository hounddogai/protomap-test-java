package com.acme.finance.fpna.scenario.allocation;

import java.util.List;

/** A rule a scenario target must pass. Check returns its problems, or none. */
public interface ScenarioTargetRule {
    List<String> check(ScenarioTarget item);
}

package com.acme.finance.fpna.scenario.rollup;

import java.util.List;

/** A rule a scenario assignment must pass. Check returns its problems, or none. */
public interface ScenarioAssignmentRule {
    List<String> check(ScenarioAssignment item);
}

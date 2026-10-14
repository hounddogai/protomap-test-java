package com.acme.finance.fpna.scenario.scenarioaudit;

import java.util.List;

/** A rule a default scenario schedule must pass. Check returns its problems, or none. */
public interface DefaultScenarioScheduleRule {
    List<String> check(DefaultScenarioSchedule item);
}

package com.acme.finance.fpna.scenario.template;

import java.util.List;

/** A rule a scenario schedule must pass. Check returns its problems, or none. */
public interface ScenarioScheduleRule {
    List<String> check(ScenarioSchedule item);
}

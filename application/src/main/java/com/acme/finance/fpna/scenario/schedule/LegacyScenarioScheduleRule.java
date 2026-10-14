package com.acme.finance.fpna.scenario.schedule;

import java.util.List;

/** A rule a legacy scenario schedule must pass. Check returns its problems, or none. */
public interface LegacyScenarioScheduleRule {
    List<String> check(LegacyScenarioSchedule item);
}

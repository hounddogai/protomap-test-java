package com.acme.finance.fpna.scenario.estimate;

import java.util.List;

/** A rule a regional scenario schedule must pass. Check returns its problems, or none. */
public interface RegionalScenarioScheduleRule {
    List<String> check(RegionalScenarioSchedule item);
}

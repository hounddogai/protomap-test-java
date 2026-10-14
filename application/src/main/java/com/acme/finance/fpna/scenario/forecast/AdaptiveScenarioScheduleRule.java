package com.acme.finance.fpna.scenario.forecast;

import java.util.List;

/** A rule a adaptive scenario schedule must pass. Check returns its problems, or none. */
public interface AdaptiveScenarioScheduleRule {
    List<String> check(AdaptiveScenarioSchedule item);
}

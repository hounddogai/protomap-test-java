package com.acme.finance.fpna.scenario.schedule;

import java.util.List;

/** A rule a scenario metric must pass. Check returns its problems, or none. */
public interface ScenarioMetricRule {
    List<String> check(ScenarioMetric item);
}

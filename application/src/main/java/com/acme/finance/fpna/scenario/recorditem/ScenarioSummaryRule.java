package com.acme.finance.fpna.scenario.recorditem;

import java.util.List;

/** A rule a scenario summary must pass. Check returns its problems, or none. */
public interface ScenarioSummaryRule {
    List<String> check(ScenarioSummary item);
}

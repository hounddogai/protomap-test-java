package com.acme.finance.fpna.scenario.rollup;

import java.util.List;

/** A rule a scenario exception must pass. Check returns its problems, or none. */
public interface ScenarioExceptionRule {
    List<String> check(ScenarioException item);
}

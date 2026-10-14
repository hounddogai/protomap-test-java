package com.acme.finance.fpna.scenario.mapping;

import java.util.List;

/** A rule a scenario mapping must pass. Check returns its problems, or none. */
public interface ScenarioMappingRule {
    List<String> check(ScenarioMapping item);
}

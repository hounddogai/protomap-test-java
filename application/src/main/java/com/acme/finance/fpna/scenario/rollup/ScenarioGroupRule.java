package com.acme.finance.fpna.scenario.rollup;

import java.util.List;

/** A rule a scenario group must pass. Check returns its problems, or none. */
public interface ScenarioGroupRule {
    List<String> check(ScenarioGroup item);
}

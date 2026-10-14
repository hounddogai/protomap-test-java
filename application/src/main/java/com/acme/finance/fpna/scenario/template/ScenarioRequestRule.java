package com.acme.finance.fpna.scenario.template;

import java.util.List;

/** A rule a scenario request must pass. Check returns its problems, or none. */
public interface ScenarioRequestRule {
    List<String> check(ScenarioRequest item);
}

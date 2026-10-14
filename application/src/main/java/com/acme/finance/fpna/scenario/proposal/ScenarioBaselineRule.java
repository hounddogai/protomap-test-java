package com.acme.finance.fpna.scenario.proposal;

import java.util.List;

/** A rule a scenario baseline must pass. Check returns its problems, or none. */
public interface ScenarioBaselineRule {
    List<String> check(ScenarioBaseline item);
}

package com.acme.finance.fpna.scenario.audit;

import java.util.List;

/** A rule a scenario rollup must pass. Check returns its problems, or none. */
public interface ScenarioRollupRule {
    List<String> check(ScenarioRollup item);
}

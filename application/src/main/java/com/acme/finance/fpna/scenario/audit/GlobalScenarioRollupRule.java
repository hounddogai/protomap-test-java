package com.acme.finance.fpna.scenario.audit;

import java.util.List;

/** A rule a global scenario rollup must pass. Check returns its problems, or none. */
public interface GlobalScenarioRollupRule {
    List<String> check(GlobalScenarioRollup item);
}

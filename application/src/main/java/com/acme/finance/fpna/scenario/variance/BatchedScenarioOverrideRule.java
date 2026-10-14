package com.acme.finance.fpna.scenario.variance;

import java.util.List;

/** A rule a batched scenario override must pass. Check returns its problems, or none. */
public interface BatchedScenarioOverrideRule {
    List<String> check(BatchedScenarioOverride item);
}

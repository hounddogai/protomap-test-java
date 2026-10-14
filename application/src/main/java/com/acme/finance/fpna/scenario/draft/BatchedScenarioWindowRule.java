package com.acme.finance.fpna.scenario.draft;

import java.util.List;

/** A rule a batched scenario window must pass. Check returns its problems, or none. */
public interface BatchedScenarioWindowRule {
    List<String> check(BatchedScenarioWindow item);
}

package com.acme.finance.fpna.scenario.claim;

import java.util.List;

/** A rule a default scenario window must pass. Check returns its problems, or none. */
public interface DefaultScenarioWindowRule {
    List<String> check(DefaultScenarioWindow item);
}

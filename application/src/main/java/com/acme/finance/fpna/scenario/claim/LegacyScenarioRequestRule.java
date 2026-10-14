package com.acme.finance.fpna.scenario.claim;

import java.util.List;

/** A rule a legacy scenario request must pass. Check returns its problems, or none. */
public interface LegacyScenarioRequestRule {
    List<String> check(LegacyScenarioRequest item);
}

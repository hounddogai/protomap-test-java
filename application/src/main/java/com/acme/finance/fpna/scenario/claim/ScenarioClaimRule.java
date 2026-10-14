package com.acme.finance.fpna.scenario.claim;

import java.util.List;

/** A rule a scenario claim must pass. Check returns its problems, or none. */
public interface ScenarioClaimRule {
    List<String> check(ScenarioClaim item);
}

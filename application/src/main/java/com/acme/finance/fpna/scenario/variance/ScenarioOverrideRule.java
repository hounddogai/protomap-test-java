package com.acme.finance.fpna.scenario.variance;

import java.util.List;

/** A rule a scenario override must pass. Check returns its problems, or none. */
public interface ScenarioOverrideRule {
    List<String> check(ScenarioOverride item);
}

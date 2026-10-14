package com.acme.finance.fpna.scenario.bundle;

import java.util.List;

/** A rule a scenario bundle must pass. Check returns its problems, or none. */
public interface ScenarioBundleRule {
    List<String> check(ScenarioBundle item);
}

package com.acme.finance.fpna.scenario.draft;

import java.util.List;

/** A rule a rolling scenario bundle must pass. Check returns its problems, or none. */
public interface RollingScenarioBundleRule {
    List<String> check(RollingScenarioBundle item);
}

package com.acme.finance.fpna.scenario.scenariobundle;

import java.util.List;

/** A rule a regional scenario batch must pass. Check returns its problems, or none. */
public interface RegionalScenarioBatchRule {
    List<String> check(RegionalScenarioBatch item);
}

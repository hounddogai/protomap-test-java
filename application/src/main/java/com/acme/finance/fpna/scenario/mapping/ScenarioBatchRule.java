package com.acme.finance.fpna.scenario.mapping;

import java.util.List;

/** A rule a scenario batch must pass. Check returns its problems, or none. */
public interface ScenarioBatchRule {
    List<String> check(ScenarioBatch item);
}

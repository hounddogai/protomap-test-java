package com.acme.finance.fpna.scenario.draft;

import java.util.List;

/** A rule a weighted scenario cycle must pass. Check returns its problems, or none. */
public interface WeightedScenarioCycleRule {
    List<String> check(WeightedScenarioCycle item);
}

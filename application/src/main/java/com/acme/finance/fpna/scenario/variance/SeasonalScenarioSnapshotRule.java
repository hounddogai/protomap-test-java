package com.acme.finance.fpna.scenario.variance;

import java.util.List;

/** A rule a seasonal scenario snapshot must pass. Check returns its problems, or none. */
public interface SeasonalScenarioSnapshotRule {
    List<String> check(SeasonalScenarioSnapshot item);
}

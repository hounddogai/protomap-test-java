package com.acme.finance.fpna.scenario.audit;

import java.util.List;

/** A rule a scenario snapshot must pass. Check returns its problems, or none. */
public interface ScenarioSnapshotRule {
    List<String> check(ScenarioSnapshot item);
}

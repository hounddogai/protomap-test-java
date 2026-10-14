package com.acme.finance.fpna.scenario.recorditem;

import java.util.List;

/** A rule a scenario record must pass. Check returns its problems, or none. */
public interface ScenarioRecordRule {
    List<String> check(ScenarioRecord item);
}

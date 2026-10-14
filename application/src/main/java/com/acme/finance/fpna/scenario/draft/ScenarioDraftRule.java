package com.acme.finance.fpna.scenario.draft;

import java.util.List;

/** A rule a scenario draft must pass. Check returns its problems, or none. */
public interface ScenarioDraftRule {
    List<String> check(ScenarioDraft item);
}

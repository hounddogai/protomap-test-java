package com.acme.finance.fpna.scenario.audit;

import java.util.List;

/** A rule a scenario adjustment must pass. Check returns its problems, or none. */
public interface ScenarioAdjustmentRule {
    List<String> check(ScenarioAdjustment item);
}

package com.acme.finance.fpna.scenario.milestone;

import java.util.List;

/** A rule a scenario budget must pass. Check returns its problems, or none. */
public interface ScenarioBudgetRule {
    List<String> check(ScenarioBudget item);
}

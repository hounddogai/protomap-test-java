package com.acme.finance.fpna.scenario.slot;

import java.util.List;

/** A rule a weighted scenario plan must pass. Check returns its problems, or none. */
public interface WeightedScenarioPlanRule {
    List<String> check(WeightedScenarioPlan item);
}

package com.acme.finance.fpna.scenario.allocation;

import java.util.List;

/** A rule a scenario allocation must pass. Check returns its problems, or none. */
public interface ScenarioAllocationRule {
    List<String> check(ScenarioAllocation item);
}

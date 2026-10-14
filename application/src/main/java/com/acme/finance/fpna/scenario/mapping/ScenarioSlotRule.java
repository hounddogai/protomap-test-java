package com.acme.finance.fpna.scenario.mapping;

import java.util.List;

/** A rule a scenario slot must pass. Check returns its problems, or none. */
public interface ScenarioSlotRule {
    List<String> check(ScenarioSlot item);
}

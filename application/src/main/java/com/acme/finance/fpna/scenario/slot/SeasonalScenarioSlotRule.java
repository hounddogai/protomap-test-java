package com.acme.finance.fpna.scenario.slot;

import java.util.List;

/** A rule a seasonal scenario slot must pass. Check returns its problems, or none. */
public interface SeasonalScenarioSlotRule {
    List<String> check(SeasonalScenarioSlot item);
}

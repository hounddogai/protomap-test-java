package com.acme.finance.fpna.scenario.slot;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal scenario slots by code. */
public interface SeasonalScenarioSlotStore {
    Optional<SeasonalScenarioSlot> find(String code);

    void save(SeasonalScenarioSlot item);

    boolean remove(String code);

    List<SeasonalScenarioSlot> list();
}

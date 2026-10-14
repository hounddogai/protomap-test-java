package com.acme.finance.fpna.scenario.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps scenario slots by code. */
public interface ScenarioSlotStore {
    Optional<ScenarioSlot> find(String code);

    void save(ScenarioSlot item);

    boolean remove(String code);

    List<ScenarioSlot> list();
}

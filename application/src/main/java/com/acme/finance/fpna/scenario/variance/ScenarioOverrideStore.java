package com.acme.finance.fpna.scenario.variance;

import java.util.List;
import java.util.Optional;

/** Keeps scenario overrides by code. */
public interface ScenarioOverrideStore {
    Optional<ScenarioOverride> find(String code);

    void save(ScenarioOverride item);

    boolean remove(String code);

    List<ScenarioOverride> list();
}

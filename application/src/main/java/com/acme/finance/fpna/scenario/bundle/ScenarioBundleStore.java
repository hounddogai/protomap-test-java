package com.acme.finance.fpna.scenario.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps scenario bundles by code. */
public interface ScenarioBundleStore {
    Optional<ScenarioBundle> find(String code);

    void save(ScenarioBundle item);

    boolean remove(String code);

    List<ScenarioBundle> list();
}

package com.acme.finance.fpna.scenario.draft;

import java.util.List;
import java.util.Optional;

/** Keeps rolling scenario bundles by code. */
public interface RollingScenarioBundleStore {
    Optional<RollingScenarioBundle> find(String code);

    void save(RollingScenarioBundle item);

    boolean remove(String code);

    List<RollingScenarioBundle> list();
}

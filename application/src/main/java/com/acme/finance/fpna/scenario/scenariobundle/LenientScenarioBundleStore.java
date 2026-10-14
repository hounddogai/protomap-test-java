package com.acme.finance.fpna.scenario.scenariobundle;

import java.util.List;
import java.util.Optional;

/** Keeps lenient scenario bundles by code. */
public interface LenientScenarioBundleStore {
    Optional<LenientScenarioBundle> find(String code);

    void save(LenientScenarioBundle item);

    boolean remove(String code);

    List<LenientScenarioBundle> list();
}

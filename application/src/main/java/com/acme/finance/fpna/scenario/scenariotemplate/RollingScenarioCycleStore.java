package com.acme.finance.fpna.scenario.scenariotemplate;

import java.util.List;
import java.util.Optional;

/** Keeps rolling scenario cycles by code. */
public interface RollingScenarioCycleStore {
    Optional<RollingScenarioCycle> find(String code);

    void save(RollingScenarioCycle item);

    boolean remove(String code);

    List<RollingScenarioCycle> list();
}

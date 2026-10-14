package com.acme.finance.fpna.scenario.slot;

import java.util.List;
import java.util.Optional;

/** Keeps scenario thresholds by code. */
public interface ScenarioThresholdStore {
    Optional<ScenarioThreshold> find(String code);

    void save(ScenarioThreshold item);

    boolean remove(String code);

    List<ScenarioThreshold> list();
}

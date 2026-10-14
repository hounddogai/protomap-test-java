package com.acme.finance.fpna.scenario.template;

import java.util.List;
import java.util.Optional;

/** Keeps scenario requests by code. */
public interface ScenarioRequestStore {
    Optional<ScenarioRequest> find(String code);

    void save(ScenarioRequest item);

    boolean remove(String code);

    List<ScenarioRequest> list();
}

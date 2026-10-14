package com.acme.finance.fpna.scenario.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps scenario exceptions by code. */
public interface ScenarioExceptionStore {
    Optional<ScenarioException> find(String code);

    void save(ScenarioException item);

    boolean remove(String code);

    List<ScenarioException> list();
}

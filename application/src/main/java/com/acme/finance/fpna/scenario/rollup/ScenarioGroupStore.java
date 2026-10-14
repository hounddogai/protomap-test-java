package com.acme.finance.fpna.scenario.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps scenario groups by code. */
public interface ScenarioGroupStore {
    Optional<ScenarioGroup> find(String code);

    void save(ScenarioGroup item);

    boolean remove(String code);

    List<ScenarioGroup> list();
}

package com.acme.finance.fpna.scenario.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps scenario baselines by code. */
public interface ScenarioBaselineStore {
    Optional<ScenarioBaseline> find(String code);

    void save(ScenarioBaseline item);

    boolean remove(String code);

    List<ScenarioBaseline> list();
}

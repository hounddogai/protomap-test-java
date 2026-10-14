package com.acme.finance.fpna.scenario.scenariotemplate;

import java.util.List;
import java.util.Optional;

/** Keeps global scenario variances by code. */
public interface GlobalScenarioVarianceStore {
    Optional<GlobalScenarioVariance> find(String code);

    void save(GlobalScenarioVariance item);

    boolean remove(String code);

    List<GlobalScenarioVariance> list();
}

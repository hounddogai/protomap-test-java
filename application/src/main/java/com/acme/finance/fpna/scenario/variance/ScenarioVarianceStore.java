package com.acme.finance.fpna.scenario.variance;

import java.util.List;
import java.util.Optional;

/** Keeps scenario variances by code. */
public interface ScenarioVarianceStore {
    Optional<ScenarioVariance> find(String code);

    void save(ScenarioVariance item);

    boolean remove(String code);

    List<ScenarioVariance> list();
}

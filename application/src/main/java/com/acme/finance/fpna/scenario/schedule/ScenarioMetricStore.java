package com.acme.finance.fpna.scenario.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps scenario metrics by code. */
public interface ScenarioMetricStore {
    Optional<ScenarioMetric> find(String code);

    void save(ScenarioMetric item);

    boolean remove(String code);

    List<ScenarioMetric> list();
}

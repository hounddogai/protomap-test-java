package com.acme.finance.fpna.scenario.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps scenario summaries by code. */
public interface ScenarioSummaryStore {
    Optional<ScenarioSummary> find(String code);

    void save(ScenarioSummary item);

    boolean remove(String code);

    List<ScenarioSummary> list();
}

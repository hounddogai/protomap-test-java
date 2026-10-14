package com.acme.finance.fpna.scenario.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps capped scenario summaries by code. */
public interface CappedScenarioSummaryStore {
    Optional<CappedScenarioSummary> find(String code);

    void save(CappedScenarioSummary item);

    boolean remove(String code);

    List<CappedScenarioSummary> list();
}

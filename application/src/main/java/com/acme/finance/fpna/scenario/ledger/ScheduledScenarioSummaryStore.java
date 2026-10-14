package com.acme.finance.fpna.scenario.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled scenario summaries by code. */
public interface ScheduledScenarioSummaryStore {
    Optional<ScheduledScenarioSummary> find(String code);

    void save(ScheduledScenarioSummary item);

    boolean remove(String code);

    List<ScheduledScenarioSummary> list();
}

package com.acme.finance.fpna.scenario.draft;

import java.util.List;
import java.util.Optional;

/** Keeps batched scenario windows by code. */
public interface BatchedScenarioWindowStore {
    Optional<BatchedScenarioWindow> find(String code);

    void save(BatchedScenarioWindow item);

    boolean remove(String code);

    List<BatchedScenarioWindow> list();
}

package com.acme.finance.fpna.scenario.variance;

import java.util.List;
import java.util.Optional;

/** Keeps batched scenario overrides by code. */
public interface BatchedScenarioOverrideStore {
    Optional<BatchedScenarioOverride> find(String code);

    void save(BatchedScenarioOverride item);

    boolean remove(String code);

    List<BatchedScenarioOverride> list();
}

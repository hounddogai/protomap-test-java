package com.acme.finance.fpna.scenario.claim;

import java.util.List;
import java.util.Optional;

/** Keeps legacy scenario requests by code. */
public interface LegacyScenarioRequestStore {
    Optional<LegacyScenarioRequest> find(String code);

    void save(LegacyScenarioRequest item);

    boolean remove(String code);

    List<LegacyScenarioRequest> list();
}

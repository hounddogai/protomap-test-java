package com.acme.finance.fpna.scenario.draft;

import java.util.List;
import java.util.Optional;

/** Keeps weighted scenario cycles by code. */
public interface WeightedScenarioCycleStore {
    Optional<WeightedScenarioCycle> find(String code);

    void save(WeightedScenarioCycle item);

    boolean remove(String code);

    List<WeightedScenarioCycle> list();
}

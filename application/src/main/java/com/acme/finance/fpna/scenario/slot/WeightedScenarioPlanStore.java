package com.acme.finance.fpna.scenario.slot;

import java.util.List;
import java.util.Optional;

/** Keeps weighted scenario plans by code. */
public interface WeightedScenarioPlanStore {
    Optional<WeightedScenarioPlan> find(String code);

    void save(WeightedScenarioPlan item);

    boolean remove(String code);

    List<WeightedScenarioPlan> list();
}

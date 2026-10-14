package com.acme.finance.fpna.scenario.slot;

import java.util.List;
import java.util.Optional;

/** Keeps scenario cycles by code. */
public interface ScenarioCycleStore {
    Optional<ScenarioCycle> find(String code);

    void save(ScenarioCycle item);

    boolean remove(String code);

    List<ScenarioCycle> list();
}

package com.acme.finance.fpna.scenario.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps scenario batches by code. */
public interface ScenarioBatchStore {
    Optional<ScenarioBatch> find(String code);

    void save(ScenarioBatch item);

    boolean remove(String code);

    List<ScenarioBatch> list();
}

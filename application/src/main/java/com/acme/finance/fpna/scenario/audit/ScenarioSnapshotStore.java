package com.acme.finance.fpna.scenario.audit;

import java.util.List;
import java.util.Optional;

/** Keeps scenario snapshots by code. */
public interface ScenarioSnapshotStore {
    Optional<ScenarioSnapshot> find(String code);

    void save(ScenarioSnapshot item);

    boolean remove(String code);

    List<ScenarioSnapshot> list();
}

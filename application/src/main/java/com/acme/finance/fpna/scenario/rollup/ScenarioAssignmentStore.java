package com.acme.finance.fpna.scenario.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps scenario assignments by code. */
public interface ScenarioAssignmentStore {
    Optional<ScenarioAssignment> find(String code);

    void save(ScenarioAssignment item);

    boolean remove(String code);

    List<ScenarioAssignment> list();
}

package com.acme.finance.fpna.scenario.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps scenario allocations by code. */
public interface ScenarioAllocationStore {
    Optional<ScenarioAllocation> find(String code);

    void save(ScenarioAllocation item);

    boolean remove(String code);

    List<ScenarioAllocation> list();
}

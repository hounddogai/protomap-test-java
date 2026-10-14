package com.acme.finance.fpna.scenario.claim;

import java.util.List;
import java.util.Optional;

/** Keeps scenario claims by code. */
public interface ScenarioClaimStore {
    Optional<ScenarioClaim> find(String code);

    void save(ScenarioClaim item);

    boolean remove(String code);

    List<ScenarioClaim> list();
}

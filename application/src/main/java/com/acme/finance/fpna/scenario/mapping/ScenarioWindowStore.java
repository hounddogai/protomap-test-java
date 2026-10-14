package com.acme.finance.fpna.scenario.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps scenario windows by code. */
public interface ScenarioWindowStore {
    Optional<ScenarioWindow> find(String code);

    void save(ScenarioWindow item);

    boolean remove(String code);

    List<ScenarioWindow> list();
}

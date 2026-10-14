package com.acme.finance.fpna.scenario.claim;

import java.util.List;
import java.util.Optional;

/** Keeps default scenario windows by code. */
public interface DefaultScenarioWindowStore {
    Optional<DefaultScenarioWindow> find(String code);

    void save(DefaultScenarioWindow item);

    boolean remove(String code);

    List<DefaultScenarioWindow> list();
}

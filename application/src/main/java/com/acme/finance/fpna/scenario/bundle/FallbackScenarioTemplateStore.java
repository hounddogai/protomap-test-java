package com.acme.finance.fpna.scenario.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps fallback scenario templates by code. */
public interface FallbackScenarioTemplateStore {
    Optional<FallbackScenarioTemplate> find(String code);

    void save(FallbackScenarioTemplate item);

    boolean remove(String code);

    List<FallbackScenarioTemplate> list();
}

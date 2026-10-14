package com.acme.finance.fpna.scenario.notice;

import java.util.List;
import java.util.Optional;

/** Keeps scenario tiers by code. */
public interface ScenarioTierStore {
    Optional<ScenarioTier> find(String code);

    void save(ScenarioTier item);

    boolean remove(String code);

    List<ScenarioTier> list();
}

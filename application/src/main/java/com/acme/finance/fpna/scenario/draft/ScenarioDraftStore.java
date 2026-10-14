package com.acme.finance.fpna.scenario.draft;

import java.util.List;
import java.util.Optional;

/** Keeps scenario drafts by code. */
public interface ScenarioDraftStore {
    Optional<ScenarioDraft> find(String code);

    void save(ScenarioDraft item);

    boolean remove(String code);

    List<ScenarioDraft> list();
}

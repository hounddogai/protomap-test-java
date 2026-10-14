package com.acme.finance.closeops.elimination.rule;

import java.util.List;
import java.util.Optional;

/** Keeps fallback elimination cycles by code. */
public interface FallbackEliminationCycleStore {
    Optional<FallbackEliminationCycle> find(String code);

    void save(FallbackEliminationCycle item);

    boolean remove(String code);

    List<FallbackEliminationCycle> list();
}

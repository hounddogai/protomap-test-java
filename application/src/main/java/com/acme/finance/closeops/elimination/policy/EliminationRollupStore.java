package com.acme.finance.closeops.elimination.policy;

import java.util.List;
import java.util.Optional;

/** Keeps elimination rollups by code. */
public interface EliminationRollupStore {
    Optional<EliminationRollup> find(String code);

    void save(EliminationRollup item);

    boolean remove(String code);

    List<EliminationRollup> list();
}

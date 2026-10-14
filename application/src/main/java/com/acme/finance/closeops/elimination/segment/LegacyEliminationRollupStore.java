package com.acme.finance.closeops.elimination.segment;

import java.util.List;
import java.util.Optional;

/** Keeps legacy elimination rollups by code. */
public interface LegacyEliminationRollupStore {
    Optional<LegacyEliminationRollup> find(String code);

    void save(LegacyEliminationRollup item);

    boolean remove(String code);

    List<LegacyEliminationRollup> list();
}

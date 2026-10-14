package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.List;
import java.util.Optional;

/** Keeps rolling elimination rollups by code. */
public interface RollingEliminationRollupStore {
    Optional<RollingEliminationRollup> find(String code);

    void save(RollingEliminationRollup item);

    boolean remove(String code);

    List<RollingEliminationRollup> list();
}

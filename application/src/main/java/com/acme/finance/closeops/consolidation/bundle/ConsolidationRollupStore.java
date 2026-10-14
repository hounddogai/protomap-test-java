package com.acme.finance.closeops.consolidation.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation rollups by code. */
public interface ConsolidationRollupStore {
    Optional<ConsolidationRollup> find(String code);

    void save(ConsolidationRollup item);

    boolean remove(String code);

    List<ConsolidationRollup> list();
}

package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import java.util.List;
import java.util.Optional;

/** Keeps global consolidation rollups by code. */
public interface GlobalConsolidationRollupStore {
    Optional<GlobalConsolidationRollup> find(String code);

    void save(GlobalConsolidationRollup item);

    boolean remove(String code);

    List<GlobalConsolidationRollup> list();
}

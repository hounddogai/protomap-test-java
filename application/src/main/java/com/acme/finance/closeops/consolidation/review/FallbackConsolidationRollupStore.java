package com.acme.finance.closeops.consolidation.review;

import java.util.List;
import java.util.Optional;

/** Keeps fallback consolidation rollups by code. */
public interface FallbackConsolidationRollupStore {
    Optional<FallbackConsolidationRollup> find(String code);

    void save(FallbackConsolidationRollup item);

    boolean remove(String code);

    List<FallbackConsolidationRollup> list();
}

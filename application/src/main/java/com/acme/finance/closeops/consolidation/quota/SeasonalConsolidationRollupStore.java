package com.acme.finance.closeops.consolidation.quota;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal consolidation rollups by code. */
public interface SeasonalConsolidationRollupStore {
    Optional<SeasonalConsolidationRollup> find(String code);

    void save(SeasonalConsolidationRollup item);

    boolean remove(String code);

    List<SeasonalConsolidationRollup> list();
}

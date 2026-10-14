package com.acme.finance.closeops.periodclose.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps fallback period close rollups by code. */
public interface FallbackPeriodCloseRollupStore {
    Optional<FallbackPeriodCloseRollup> find(String code);

    void save(FallbackPeriodCloseRollup item);

    boolean remove(String code);

    List<FallbackPeriodCloseRollup> list();
}

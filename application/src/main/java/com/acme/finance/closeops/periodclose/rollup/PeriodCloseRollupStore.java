package com.acme.finance.closeops.periodclose.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps period close rollups by code. */
public interface PeriodCloseRollupStore {
    Optional<PeriodCloseRollup> find(String code);

    void save(PeriodCloseRollup item);

    boolean remove(String code);

    List<PeriodCloseRollup> list();
}

package com.acme.finance.closeops.periodclose.closewindow;

import java.util.List;
import java.util.Optional;

/** Keeps strict period close batches by code. */
public interface StrictPeriodCloseBatchStore {
    Optional<StrictPeriodCloseBatch> find(String code);

    void save(StrictPeriodCloseBatch item);

    boolean remove(String code);

    List<StrictPeriodCloseBatch> list();
}

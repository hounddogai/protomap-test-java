package com.acme.finance.closeops.periodclose.variance;

import java.util.List;
import java.util.Optional;

/** Keeps period close batches by code. */
public interface PeriodCloseBatchStore {
    Optional<PeriodCloseBatch> find(String code);

    void save(PeriodCloseBatch item);

    boolean remove(String code);

    List<PeriodCloseBatch> list();
}

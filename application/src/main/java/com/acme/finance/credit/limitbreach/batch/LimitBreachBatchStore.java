package com.acme.finance.credit.limitbreach.batch;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach batches by code. */
public interface LimitBreachBatchStore {
    Optional<LimitBreachBatch> find(String code);

    void save(LimitBreachBatch item);

    boolean remove(String code);

    List<LimitBreachBatch> list();
}

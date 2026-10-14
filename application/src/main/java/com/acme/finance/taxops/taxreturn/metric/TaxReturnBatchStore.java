package com.acme.finance.taxops.taxreturn.metric;

import java.util.List;
import java.util.Optional;

/** Keeps tax return batches by code. */
public interface TaxReturnBatchStore {
    Optional<TaxReturnBatch> find(String code);

    void save(TaxReturnBatch item);

    boolean remove(String code);

    List<TaxReturnBatch> list();
}

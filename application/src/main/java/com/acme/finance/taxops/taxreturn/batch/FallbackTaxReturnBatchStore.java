package com.acme.finance.taxops.taxreturn.batch;

import java.util.List;
import java.util.Optional;

/** Keeps fallback tax return batches by code. */
public interface FallbackTaxReturnBatchStore {
    Optional<FallbackTaxReturnBatch> find(String code);

    void save(FallbackTaxReturnBatch item);

    boolean remove(String code);

    List<FallbackTaxReturnBatch> list();
}

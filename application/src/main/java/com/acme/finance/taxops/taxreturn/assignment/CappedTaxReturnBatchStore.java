package com.acme.finance.taxops.taxreturn.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps capped tax return batches by code. */
public interface CappedTaxReturnBatchStore {
    Optional<CappedTaxReturnBatch> find(String code);

    void save(CappedTaxReturnBatch item);

    boolean remove(String code);

    List<CappedTaxReturnBatch> list();
}

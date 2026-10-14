package com.acme.finance.regreport.statutoryreturn.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return batches by code. */
public interface StatutoryReturnBatchStore {
    Optional<StatutoryReturnBatch> find(String code);

    void save(StatutoryReturnBatch item);

    boolean remove(String code);

    List<StatutoryReturnBatch> list();
}

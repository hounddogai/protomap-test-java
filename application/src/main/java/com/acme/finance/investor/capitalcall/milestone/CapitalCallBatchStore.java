package com.acme.finance.investor.capitalcall.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps capital call batches by code. */
public interface CapitalCallBatchStore {
    Optional<CapitalCallBatch> find(String code);

    void save(CapitalCallBatch item);

    boolean remove(String code);

    List<CapitalCallBatch> list();
}

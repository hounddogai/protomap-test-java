package com.acme.finance.regreport.filing.filingbaseline;

import java.util.List;
import java.util.Optional;

/** Keeps capped filing batches by code. */
public interface CappedFilingBatchStore {
    Optional<CappedFilingBatch> find(String code);

    void save(CappedFilingBatch item);

    boolean remove(String code);

    List<CappedFilingBatch> list();
}

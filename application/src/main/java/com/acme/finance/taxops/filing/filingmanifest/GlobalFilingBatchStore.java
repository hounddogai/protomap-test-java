package com.acme.finance.taxops.filing.filingmanifest;

import java.util.List;
import java.util.Optional;

/** Keeps global filing batches by code. */
public interface GlobalFilingBatchStore {
    Optional<GlobalFilingBatch> find(String code);

    void save(GlobalFilingBatch item);

    boolean remove(String code);

    List<GlobalFilingBatch> list();
}

package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation batches by code. */
public interface ReconciliationBatchStore {
    Optional<ReconciliationBatch> find(String code);

    void save(ReconciliationBatch item);

    boolean remove(String code);

    List<ReconciliationBatch> list();
}

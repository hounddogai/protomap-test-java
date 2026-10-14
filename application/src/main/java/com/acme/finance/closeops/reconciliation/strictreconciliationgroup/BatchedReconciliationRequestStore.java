package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import java.util.List;
import java.util.Optional;

/** Keeps batched reconciliation requests by code. */
public interface BatchedReconciliationRequestStore {
    Optional<BatchedReconciliationRequest> find(String code);

    void save(BatchedReconciliationRequest item);

    boolean remove(String code);

    List<BatchedReconciliationRequest> list();
}

package com.acme.finance.closeops.reconciliation.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps batched reconciliation snapshots by code. */
public interface BatchedReconciliationSnapshotStore {
    Optional<BatchedReconciliationSnapshot> find(String code);

    void save(BatchedReconciliationSnapshot item);

    boolean remove(String code);

    List<BatchedReconciliationSnapshot> list();
}

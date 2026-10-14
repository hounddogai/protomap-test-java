package com.acme.finance.spendctl.receipt.batch;

import java.util.List;
import java.util.Optional;

/** Keeps pending receipt batches by code. */
public interface PendingReceiptBatchStore {
    Optional<PendingReceiptBatch> find(String code);

    void save(PendingReceiptBatch item);

    boolean remove(String code);

    List<PendingReceiptBatch> list();
}

package com.acme.finance.spendctl.receipt.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps receipt batches by code. */
public interface ReceiptBatchStore {
    Optional<ReceiptBatch> find(String code);

    void save(ReceiptBatch item);

    boolean remove(String code);

    List<ReceiptBatch> list();
}

package com.acme.finance.spendctl.receipt.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps receipt checkpoints by code. */
public interface ReceiptCheckpointStore {
    Optional<ReceiptCheckpoint> find(String code);

    void save(ReceiptCheckpoint item);

    boolean remove(String code);

    List<ReceiptCheckpoint> list();
}

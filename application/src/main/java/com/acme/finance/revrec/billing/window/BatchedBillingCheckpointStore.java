package com.acme.finance.revrec.billing.window;

import java.util.List;
import java.util.Optional;

/** Keeps batched billing checkpoints by code. */
public interface BatchedBillingCheckpointStore {
    Optional<BatchedBillingCheckpoint> find(String code);

    void save(BatchedBillingCheckpoint item);

    boolean remove(String code);

    List<BatchedBillingCheckpoint> list();
}

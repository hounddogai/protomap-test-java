package com.acme.finance.closeops.reconciliation.metric;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation checkpoints by code. */
public interface ReconciliationCheckpointStore {
    Optional<ReconciliationCheckpoint> find(String code);

    void save(ReconciliationCheckpoint item);

    boolean remove(String code);

    List<ReconciliationCheckpoint> list();
}

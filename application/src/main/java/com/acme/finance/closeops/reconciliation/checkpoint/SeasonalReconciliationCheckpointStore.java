package com.acme.finance.closeops.reconciliation.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal reconciliation checkpoints by code. */
public interface SeasonalReconciliationCheckpointStore {
    Optional<SeasonalReconciliationCheckpoint> find(String code);

    void save(SeasonalReconciliationCheckpoint item);

    boolean remove(String code);

    List<SeasonalReconciliationCheckpoint> list();
}

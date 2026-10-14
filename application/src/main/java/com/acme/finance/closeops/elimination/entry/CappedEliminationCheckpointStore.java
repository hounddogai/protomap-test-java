package com.acme.finance.closeops.elimination.entry;

import java.util.List;
import java.util.Optional;

/** Keeps capped elimination checkpoints by code. */
public interface CappedEliminationCheckpointStore {
    Optional<CappedEliminationCheckpoint> find(String code);

    void save(CappedEliminationCheckpoint item);

    boolean remove(String code);

    List<CappedEliminationCheckpoint> list();
}

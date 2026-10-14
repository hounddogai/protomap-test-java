package com.acme.finance.closeops.elimination.rule;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive elimination checkpoints by code. */
public interface AdaptiveEliminationCheckpointStore {
    Optional<AdaptiveEliminationCheckpoint> find(String code);

    void save(AdaptiveEliminationCheckpoint item);

    boolean remove(String code);

    List<AdaptiveEliminationCheckpoint> list();
}

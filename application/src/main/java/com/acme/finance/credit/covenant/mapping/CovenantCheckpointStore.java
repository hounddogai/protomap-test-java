package com.acme.finance.credit.covenant.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps covenant checkpoints by code. */
public interface CovenantCheckpointStore {
    Optional<CovenantCheckpoint> find(String code);

    void save(CovenantCheckpoint item);

    boolean remove(String code);

    List<CovenantCheckpoint> list();
}

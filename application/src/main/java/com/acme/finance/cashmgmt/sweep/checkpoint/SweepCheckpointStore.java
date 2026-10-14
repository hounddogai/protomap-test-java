package com.acme.finance.cashmgmt.sweep.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps sweep checkpoints by code. */
public interface SweepCheckpointStore {
    Optional<SweepCheckpoint> find(String code);

    void save(SweepCheckpoint item);

    boolean remove(String code);

    List<SweepCheckpoint> list();
}

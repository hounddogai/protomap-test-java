package com.acme.finance.investor.nav.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps nav checkpoints by code. */
public interface NavCheckpointStore {
    Optional<NavCheckpoint> find(String code);

    void save(NavCheckpoint item);

    boolean remove(String code);

    List<NavCheckpoint> list();
}

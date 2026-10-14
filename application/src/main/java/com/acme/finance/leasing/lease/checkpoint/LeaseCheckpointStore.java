package com.acme.finance.leasing.lease.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps lease checkpoints by code. */
public interface LeaseCheckpointStore {
    Optional<LeaseCheckpoint> find(String code);

    void save(LeaseCheckpoint item);

    boolean remove(String code);

    List<LeaseCheckpoint> list();
}

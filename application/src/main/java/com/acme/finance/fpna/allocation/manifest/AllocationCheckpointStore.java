package com.acme.finance.fpna.allocation.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps allocation checkpoints by code. */
public interface AllocationCheckpointStore {
    Optional<AllocationCheckpoint> find(String code);

    void save(AllocationCheckpoint item);

    boolean remove(String code);

    List<AllocationCheckpoint> list();
}

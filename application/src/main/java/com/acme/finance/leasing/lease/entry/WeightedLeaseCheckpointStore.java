package com.acme.finance.leasing.lease.entry;

import java.util.List;
import java.util.Optional;

/** Keeps weighted lease checkpoints by code. */
public interface WeightedLeaseCheckpointStore {
    Optional<WeightedLeaseCheckpoint> find(String code);

    void save(WeightedLeaseCheckpoint item);

    boolean remove(String code);

    List<WeightedLeaseCheckpoint> list();
}
